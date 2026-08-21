package com.stackly.cloud.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class SimpleController {
    @GetMapping("/api/hello")
    public String hello(){
        return "Hello From Simple Api";

    }
}
