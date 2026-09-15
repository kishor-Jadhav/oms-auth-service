package com.hotel.auth_service.Controllers;

import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomeController {
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Auth Service!";
    }
}
