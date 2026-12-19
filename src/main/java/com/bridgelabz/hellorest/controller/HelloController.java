package com.bridgelabz.hellorest.controller;

import com.bridgelabz.hellorest.dto.UserDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

    /*
    Make REST Call to show Hello Mark from BridgeLabz
    - Use GET Request Method and pass name as query parameter
    */
    @GetMapping("/query")
    public String sayHelloQuery(@RequestParam String name) {      // name comes after ? in the URL
        return "Hello " + name + " from BridgeLabz";
    }

    /*
    Make REST Call to show Hello Mark from BridgeLabz
    - Use GET Request Method and pass name as path variable
    */
    @GetMapping("/param/{name}")
    public String sayHelloParam(@PathVariable String name) {      // name is part of the URL path
        return "Hello " + name + " from BridgeLabz";
    }

    /*
    Make REST Call to show Hello Mark Taylor from BridgeLabz
    - Use POST Request Method and pass first name and last name in the Body
    - Create User DTO Bean with firstName and lastName as attributes
    */
    @PostMapping("/post")
    public String sayHelloPost(@RequestBody UserDTO user) {       // JSON body is converted to UserDTO
        return "Hello " + user.getFirstName() + " " + user.getLastName() + " from BridgeLabz";
    }

    /*
    Make REST Call to show Hello Mark Taylor from BridgeLabz
    - Use PUT Request Method and pass first name as Path Variable and last name as Query Parameter
    */
    // Spring treats /Mark and /Mark/ as different URLs, so both are mapped
    @PutMapping({"/put/{firstName}", "/put/{firstName}/"})
    public String sayHelloPut(@PathVariable String firstName, @RequestParam String lastName) {
        return "Hello " + firstName + " " + lastName + " from BridgeLabz";
    }
}
