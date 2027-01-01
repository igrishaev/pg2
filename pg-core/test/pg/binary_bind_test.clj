(ns pg.binary-bind-test
  (:import
   java.nio.ByteBuffer)
  (:require
   [clojure.test :refer [deftest is use-fixtures]]
   [pg.core :as pg]
   [pg.integration :refer [*CONFIG-BIN* fix-multi-port]]))


(use-fixtures :each fix-multi-port)


(deftest test-buffer-ranges
  (with-open [conn (pg/connect *CONFIG-BIN*)]
    (pg/with-statement [stmt conn "select $1::bytea as payload"]
      (let [data (byte-array [0 1 2 3 4 5])
            heap (ByteBuffer/wrap data 2 3)
            direct (doto (ByteBuffer/allocateDirect 6)
                     (.put data)
                     (.position 2)
                     (.limit 5))
            send! (fn [buf]
                    (-> (pg/execute-statement conn stmt {:params [buf]})
                        first :payload vec))]
        (doseq [^ByteBuffer buf [heap (.slice heap) (.asReadOnlyBuffer heap)
                                 direct (.asReadOnlyBuffer direct)]]
          (let [pos (.position buf)
                end (.limit buf)]
            (is (= [2 3 4] (send! buf)))
            (is (= [2 3 4] (send! buf)))
            (is (= [pos end] [(.position buf) (.limit buf)]))))
        (is (= [] (send! (.position heap 5))))
        (.put direct 2 (byte 42))
        (is (= [42 3 4] (send! direct)))
        (let [large (doto (ByteBuffer/allocateDirect 20000)
                      (.put 19999 (byte 1)))]
          (is (= (conj (vec (repeat 19999 0)) 1) (send! large))))))))
