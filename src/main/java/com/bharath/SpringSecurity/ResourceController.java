package com.bharath.SpringSecurity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/")
public class ResourceController {

    @GetMapping("/message")
    public String getMessage() {

        return """
                This our resource
                needs to be controlled
                in our Spring Security project.""";

    }
}
