package com.walter.springboot.webapp.springboot_web.controllers;

import com.walter.springboot.webapp.springboot_web.models.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.*;

@Controller
public class UserController {
    @GetMapping("/details")
    public String details(Model model){
        User user= new User("walter","salcedo");
        user.setEmail("wjesus88@gmail.com");
        model.addAttribute("title", "Hola mundo de java");
        model.addAttribute("user", user);
        // model.addAttribute("name", "walter");
        //model.addAttribute("lastname", "rivera");

        return "details";
    }


    @GetMapping("/list")
    public String list(Model model){

        //model.addAttribute("users",users);
        model.addAttribute("title","titulo de la lista");
        return "list";
    }

    @ModelAttribute("users")
    public List<User> usersModel() {
        return Arrays.asList(
                new User("walter", "rivera", "watler@hotmail.com"),
                new User("jesus", "salcedo"),
                new User("estele", "salcedo"));
    }


    @GetMapping("/detailsm")
    public String detailsm(Map<String, Object> model) {
        model.put("title","estoy iniciando con java ");
        model.put("name","walter");
        return "detailsm";
    }
}

