package com.bs.spring_security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest")
public class SecurityController {

    @GetMapping("/public")
    public String publicEndPoint(){
        return "This is public endpoint";
    }

    @GetMapping("/admin")
    public String adminEndPoint(){
        return "This is admin endpoint";
    }

    @GetMapping("/user")
    public String userEndPoint(){
        return "This is user endpoint";
    }



}
