package com.walter.springboot.webapp.springboot_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class UserController {
    @GetMapping("/details")
    public String details(Map<String, Object> model){
        model.put("title", "Hola mundo de java");
        model.put("name", "walter");
        model.put("lastname", "rivera");

        return "details";
    }
}
