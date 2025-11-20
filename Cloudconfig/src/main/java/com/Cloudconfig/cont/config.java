package com.Cloudconfig.cont;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/config")
public class config {


    @GetMapping("/get")
    public String get(){
        return "Hello Cloud Config";
    }
}
