package com.example.DemoSpringDimaProject.controller;

import com.example.DemoSpringDimaProject.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private TestService service;

    @GetMapping("/getUserNames")
    public String test() {
        return service.getNames();
    }

    @GetMapping("/craft")
    public String craft() {
        return "Hello Craft 777";
    }

    @PostMapping("/craft")
    public String postCraft(@RequestParam String name, @RequestParam int age) {

        return service.userSave(name, age);

    }



    // GET POST PUT DELETE
}
