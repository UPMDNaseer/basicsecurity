package com.example.basicauth.basicsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("public")
    public String publicEndpoint(){
        return "This is a public endpoint. No authorization required!";
    }

    @GetMapping("private")
    public String privateEndpoint(){
        return "This is a private endpoint. You are authorized!";
    }
}
