(ns pg.integration
  (:import (java.util.concurrent Executor Executors TimeUnit))
  (:require
   [clojure.test :refer [testing]]))


(def P12 10120)
(def P13 10130)
(def P14 10140)
(def P15 10150)
(def P16 10160)
(def P17 10170)
(def P18 10180)
(def P19 10190)


(def PORTS
  [P12 P13 P14 P15 P16 P17 P18 P19])


(def HOST "127.0.0.1")
(def ^:dynamic *PORT* nil)
(def USER "test")
(def PASS "test")
(def DATABASE "test")


(def ^:dynamic *CONFIG*
  {:host HOST
   :port nil
   :user USER
   :password PASS
   :database DATABASE})


(def ^:dynamic *CONFIG-TXT*
  (assoc *CONFIG*
         :binary-encode? false
         :binary-decode? false))


(def ^:dynamic *CONFIG-BIN*
  (assoc *CONFIG*
         :binary-encode? true
         :binary-decode? true))



(def ^:dynamic *DB-SPEC*
  {:dbtype "postgres"
   :port nil
   :dbname DATABASE
   :user USER
   :password PASS})


(defn fix-multi-port [t]
  (doseq [port PORTS :when port]
    (binding [*PORT*
              port

              *CONFIG*
              (assoc *CONFIG* :port port)

              *CONFIG-TXT*
              (assoc *CONFIG-TXT* :port port)

              *CONFIG-BIN*
              (assoc *CONFIG-BIN* :port port)

              *DB-SPEC*
              (assoc *DB-SPEC* :port port)]

      (testing (format "PORT %s" port)
        (t)))))


(defn is12? []
  (= *PORT* P12))

(defn is13? []
  (= *PORT* P13))

(defn is14? []
  (= *PORT* P14))

(defn is15? []
  (= *PORT* P15))

(defn is16? []
  (= *PORT* P16))

(defn is17? []
  (= *PORT* P17))

(defn is18? []
  (= *PORT* P18))

(defn is19? []
  (= *PORT* P19))


(defn version
  "Major Postgres version of the server under *PORT*."
  []
  (get {P12 12 P13 13 P14 14 P15 15 P16 16 P17 17 P18 18 P19 19} *PORT*))


(defn with-delayed-callbacks [f]
  (let [pool (Executors/newSingleThreadScheduledExecutor)
        executor (reify Executor
                   (execute [_ task]
                     (.schedule pool ^Runnable task 150 TimeUnit/MILLISECONDS)))]
    (try
      (binding [*CONFIG-TXT* (assoc *CONFIG-TXT* :executor executor)
                *CONFIG-BIN* (assoc *CONFIG-BIN* :executor executor)]
        (f))
      (finally
        (.shutdownNow pool)))))
