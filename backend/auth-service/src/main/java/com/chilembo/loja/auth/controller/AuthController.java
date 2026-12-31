package com.chilembo.loja.auth.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController{

    @GetMapping("/ping")
    public Map<String, String> ping(){
        return Map.of(
            "servico", "auth-service",
            "status","online"
        );
    }
}