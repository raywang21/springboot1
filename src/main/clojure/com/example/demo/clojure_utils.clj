(ns com.example.demo.clojure-utils
  (:import [com.example.demo User]))

(defn foo []
  "foo2")

(defn add-user-to-db [user-repo user-map]
  (println "Received user-map:" user-map)
  (println "Keys in user-map:" (keys user-map))
  (println "Type of first key:" (type (first (keys user-map))))
  (let [user-name (get user-map "name")
        user-email (get user-map "email")]
    (println "Retrieved name (using string key):" user-name)
    (println "Retrieved email (using string key):" user-email)
    (let [user (doto (User.)
                  (.setName user-name)
                  (.setEmail user-email))]
      (.save user-repo user)
      "User saved from Clojure!")))
