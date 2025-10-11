package com.walter.springboot.webapp.springboot_web.controllers;
import com.walter.springboot.webapp.springboot_web.models.User;
import com.walter.springboot.webapp.springboot_web.models.dto.UserDto;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
class UserRestController {
    @RequestMapping(path="/details", method = RequestMethod.GET)
    public UserDto details(){
        User user= new User("walter","salcedo");
        UserDto userDto = new UserDto();
        userDto.setUser(user);
        userDto.setTitle("hola es un nuevo comienzo");
        return userDto;
    }

    @GetMapping("/list")
    public List<User> list() {
        User user = new User("gracia", "gonzales");
        User user2 = new User("cori", "ado");
        User user3 = new User("jesus", "gonzales");

        List<User> users = Arrays.asList(user,user2,user3);
//        List<User> users = new ArrayList<>();
//        users.add(user);
//        users.add(user2);
//        users.add(user3);
        return users;
    }

    @RequestMapping(path="/details-map", method = RequestMethod.GET)
    public Map<String, Object> detailsMap(){
        User user= new User("walter","salcedo");
        Map<String, Object> body = new HashMap<>();
        body.put("title", "Hola mm java");
        body.put("user", user);
        //body.put("name", "walter");
        //body.put("lastname", "rivera");

        return body;
    }

    @PostMapping(path="/create")
    public User create(@RequestBody User user){
        return user;
    }
}
