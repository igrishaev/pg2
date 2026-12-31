;; Run with PGPORT set on the pg-core test classpath:
;; java clojure.main test/notification_delivery.clj
(require '[clojure.test :as t]
         '[pg.client-test :as client]
         '[pg.integration :as integration])
(import '[java.util.concurrent Executor Executors TimeUnit])

;; Exercise the actual notification tests when executor work is queued
;; well beyond the time needed for the SQL commands to complete.
(let [pool (Executors/newScheduledThreadPool 2)
      delayed (reify Executor
                (execute [_ task]
                  (.schedule pool ^Runnable task 1200 TimeUnit/MILLISECONDS)))]
  (try
    (with-redefs [integration/PORTS [(Long/parseLong (System/getenv "PGPORT"))]]
      (binding [integration/*CONFIG-TXT* (assoc integration/*CONFIG-TXT* :executor delayed)
                integration/*CONFIG-BIN* (assoc integration/*CONFIG-BIN* :executor delayed)
                t/*report-counters* (ref t/*initial-report-counters*)]
        (t/test-vars [#'client/test-client-listen-notify-exception
                      #'client/test-client-listen-notify-different-conns
                      #'client/test-client-listen-notify
                      #'client/test-client-listen-notify-desync
                      #'client/test-client-test-poll-updates
                      #'client/test-client-await-notifications-handler])
        (let [{:keys [fail error] :as counts} @t/*report-counters*]
          (println counts)
          (when (pos? (+ fail error))
            (throw (ex-info "Delayed notification tests failed" counts))))))
    (finally
      (.shutdownNow pool)
      (shutdown-agents))))
