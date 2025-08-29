(ns com.example.demo.clojure-utils)

(defn foo []
  "foo2")

(defn add-user-to-db [user-repo user]
  (.save user-repo user)
  "User saved from Clojure!")
