package com.example.demo;

import clojure.java.api.Clojure;
import clojure.lang.IFn;
import clojure.lang.RT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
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

    @GetMapping("/adduser")
    public String addUser() {
        User user = new User();
        user.setName("Test User");
        user.setEmail("test@example.com");
        userRepository.save(user);
        return "User added successfully!";
    }
}
