package org.example.springmicroservices.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataController {

    @GetMapping(path = "/data", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getData() {
        return "Hello from Service B!";
    }
}
