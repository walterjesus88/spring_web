package com.walter.springboot.webapp.springboot_web.controllers;
import com.walter.springboot.webapp.springboot_web.models.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
class UserRestController {
    @RequestMapping(path="/details", method = RequestMethod.GET)
    public Map<String, Object> details(){
        User user= new User("walter","salcedo");
        Map<String, Object> body = new HashMap<>();
        body.put("title", "Hola mm java");
        body.put("user", user);
        //body.put("name", "walter");
        //body.put("lastname", "rivera");

        return body;
    }
}
