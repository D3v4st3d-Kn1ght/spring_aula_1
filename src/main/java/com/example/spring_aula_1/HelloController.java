package com.example.spring_aula_1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController
{
    @GetMapping("/")
    public String hello()
    {
        return "Olá mundo!";
    }
}