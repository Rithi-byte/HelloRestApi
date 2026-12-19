package com.bridgelabz.hellorest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloRestApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(HelloRestApiApplication.class, args);   // starts Tomcat on port 8080
    }
}
