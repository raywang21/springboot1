package com.example.demo;

import clojure.java.api.Clojure;
import clojure.lang.IFn;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    static {
        // Require the Clojure namespace
        Clojure.var("clojure.core", "require").invoke(Clojure.read("com.example.demo.clojure-utils"));
    }

    @GetMapping("/hello")
    public String sayHello() {
        // Get a reference to the Clojure function
        IFn fooFunction = Clojure.var("com.example.demo.clojure-utils", "foo");
        // Invoke the Clojure function and return the result
        return (String) fooFunction.invoke();
    }
}
