(ns pg.portal-locale-test
  (:require
   [clojure.edn :as edn]
   [clojure.java.shell :refer [sh]]
   [clojure.test :refer [deftest is use-fixtures]]
   [pg.core :as pg]
   [pg.integration :refer [*CONFIG-BIN* fix-multi-port]]))


(use-fixtures :each fix-multi-port)


(defn -main []
  (with-open [conn (pg/connect (edn/read-string (read-line)))]
    (pg/with-statement [stmt conn "select name from pg_cursors where name like 'p%'"]
      (prn [(not= "123" (format "%d" 123))
            (.statement (.parse stmt))
            (mapv :name (pg/execute-statement conn stmt))]))))


(deftest test-ascii-statement-and-portal-names
  ;; Isolate the formatting locale from other tests in the same JVM.
  (let [{:keys [exit out err]}
        (sh (str (System/getProperty "java.home") "/bin/java")
            "-Duser.language.format=ar" "-Duser.country.format=EG"
            "-cp" (System/getProperty "java.class.path")
            "clojure.main" "-m" "pg.portal-locale-test"
            :in (pr-str *CONFIG-BIN*))]
    (is (zero? exit) err)
    (when (zero? exit)
      (let [[localized? statement portals] (edn/read-string out)]
        (is localized?)
        (is (re-matches #"s-?[0-9]+" statement))
        (is (= 1 (count portals)))
        (is (re-matches #"p-?[0-9]+" (first portals)))))))
