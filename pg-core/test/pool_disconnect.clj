;; Run against a disposable loopback test database with the core test classpath.
;; Repeated backend termination can surface on either the socket write or read.
(require '[clojure.test :as t] '[pg.pool-test :as pool])

(let [port (parse-long (System/getenv "PGPORT"))
      test-var #'pool/test-pool-server-disconnected-health-check-default-timeout]
  (with-redefs [pool/*CONFIG* (assoc pool/*CONFIG* :port port)]
    (binding [t/*report-counters* (ref t/*initial-report-counters*)]
      (dotimes [_ 100] (t/test-var test-var))
      (println @t/*report-counters*)
      (when-not (t/successful? @t/*report-counters*)
        (System/exit 1)))))
