package com.chilembo.loja.core.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/core")
public class CoreController{
    @GetMapping("/ping")
    public Map<String, String> ping(){
        return Map.of(
            "servico","core-service",
            "status","online"
        );
    }
}