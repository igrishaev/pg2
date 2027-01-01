;; Run with PGPORT set on the pg-core test classpath:
;; java clojure.main test/notice_delivery.clj
(require '[clojure.test :as t]
         '[pg.client-test :as client]
         '[pg.integration :as integration])
(import '[java.util.concurrent Executor Executors TimeUnit])

;; Exercise the notice and negotiation tests when executor work is queued
;; well beyond the time needed for the SQL commands to complete.
(let [pool (Executors/newScheduledThreadPool 2)
      delayed (reify Executor
                (execute [_ task]
                  (.schedule pool ^Runnable task 1200 TimeUnit/MILLISECONDS)))]
  (try
    (with-redefs [integration/PORTS [(Long/parseLong (System/getenv "PGPORT"))]
                  integration/version (fn [] (Long/parseLong (or (System/getenv "PG_MAJOR") "17")))]
      (binding [integration/*CONFIG-TXT* (assoc integration/*CONFIG-TXT* :executor delayed)
                integration/*CONFIG-BIN* (assoc integration/*CONFIG-BIN* :executor delayed)
                t/*report-counters* (ref t/*initial-report-counters*)]
        (t/test-vars [#'client/test-client-notice-custom-function
                      #'client/test-client-wrong-minor-protocol])
        (let [{:keys [fail error] :as counts} @t/*report-counters*]
          (println counts)
          (when (pos? (+ fail error))
            (throw (ex-info "Delayed notice tests failed" counts))))))
    (finally
      (.shutdownNow pool)
      (shutdown-agents))))
