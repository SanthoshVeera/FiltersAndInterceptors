package com.example.FiltersAndInterceptors.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class WebController {

    @GetMapping("/hello")
    public String handlerMapper(){
        System.out.println("Inside Controller");
        return "Hi, My name is Santhosh";
    }
}
