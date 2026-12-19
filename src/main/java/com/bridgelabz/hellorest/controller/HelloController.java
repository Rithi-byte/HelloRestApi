package com.bridgelabz.hellorest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController                  // return values go straight into the response body
@RequestMapping("/hello")        // common start of every URL here
public class HelloController {

    /*
    Create a Rest Controller to demonstrate the various HTTP Methods and respond hello messages to the User.
    To begin with show Hello from BridgeLabz
    - Use GET Request Method
    */
    @GetMapping
    public String sayHello() {
        return "Hello from BridgeLabz";
    }
}
