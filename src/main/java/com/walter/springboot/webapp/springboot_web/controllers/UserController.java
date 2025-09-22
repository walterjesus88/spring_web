package com.walter.springboot.webapp.springboot_web.controllers;

import com.walter.springboot.webapp.springboot_web.models.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class UserController {
    @GetMapping("/details")
    public String details(Model model){
        User user= new User("walter","salcedo");
        model.addAttribute("title", "Hola mundo de java");
        model.addAttribute("user", user);
        // model.addAttribute("name", "walter");
        //model.addAttribute("lastname", "rivera");

        return "details";
    }
}
