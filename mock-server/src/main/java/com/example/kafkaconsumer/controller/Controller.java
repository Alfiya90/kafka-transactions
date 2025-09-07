package com.example.kafkaconsumer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/200")
    private ResponseEntity<String> getResponse200() {
        return ResponseEntity.ok().body("200");
    }
    @GetMapping("/500")
    private ResponseEntity<String> getResponse500() {
        return  ResponseEntity.internalServerError().build();
    }
}
