package com.ecommerce.user.controller;

import com.ecommerce.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class TestController {

    @GetMapping("test")
    public String getData(Principal principal){
        return "Testing user service........."+principal.getName();
    }


    @GetMapping("test1")
    public String getData11(){
        return "Testing user service.........111";
    }
}
