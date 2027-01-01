(ns pg.empty-message-test
  (:import
   java.io.ByteArrayInputStream
   java.nio.ByteBuffer
   org.pg.Connection
   org.pg.error.PGError)
  (:require
   [clojure.test :refer [deftest is testing]]))


(defn- frame-connection [tag length]
  ;; Supply one server frame to the normal decoder without a socket.
  (let [conn (Connection/connect "localhost" 5432 "test" "test" "test")
        frame (doto (ByteBuffer/allocate (max 5 (inc length)))
                (.put (byte tag))
                (.putInt length))
        input (.getDeclaredField Connection "inStream")]
    (.setAccessible input true)
    (.set input conn (ByteArrayInputStream. (.array frame)))
    conn))


(deftest test-empty-message-lengths
  (doseq [tag "123cIns"]
    (testing (str "Server message " tag)
      (let [conn (frame-connection tag 4)]
        (is (zero? (.pollNotifications conn)))
        (is (not (.isClosed conn))))
      (doseq [length [5 3]]
        (testing (str "Invalid length " length)
          (let [conn (frame-connection tag length)]
            (is (thrown? PGError (.pollNotifications conn)))
            (is (.isClosed conn))))))))
