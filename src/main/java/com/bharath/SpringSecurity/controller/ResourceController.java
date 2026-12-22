package com.bharath.SpringSecurity.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/")
public class ResourceController {

    @GetMapping("/message")
    public String getMessage(HttpServletRequest request) {



        return """
                This our resource
                needs to be controlled
                in our Spring Security project. Session ID: """ + request.getSession().getId();

    }
}
