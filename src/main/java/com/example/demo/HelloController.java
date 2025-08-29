package com.example.demo;

import clojure.java.api.Clojure;
import clojure.lang.IFn;
import clojure.lang.RT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/hello")
    public String sayHello() {
        try {
            // Dynamically load the Clojure script on each request
            RT.load("com/example/demo/clojure_utils");
        } catch (Exception e) {
            // Handle potential IOException or other loading errors
            return "Error loading Clojure script: " + e.getMessage();
        }

        // Get a reference to the Clojure function
        IFn fooFunction = Clojure.var("com.example.demo.clojure-utils", "foo");
        // Invoke the Clojure function and return the result
        return (String) fooFunction.invoke();
    }

    @PostMapping("/adduser")
    public String addUser(@RequestBody User user) {
        try {
            // Dynamically load the Clojure script on each request
            RT.load("com/example/demo/clojure_utils");
        } catch (Exception e) {
            // Handle potential IOException or other loading errors
            return "Error loading Clojure script: " + e.getMessage();
        }

        // Get a reference to the Clojure function
        IFn addUserFunction = Clojure.var("com.example.demo.clojure-utils", "add-user-to-db");
        // Invoke the Clojure function with the repository and the new user
        addUserFunction.invoke(userRepository, user);
        return "User added successfully via Clojure!";
    }
}
