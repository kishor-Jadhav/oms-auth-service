package com.hotel.auth_service.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.auth_service.DTO.ClientAccountDTO;
import com.hotel.auth_service.DTO.UserDetailsDTO;
import com.hotel.auth_service.DTO.UserMaserModel;
import com.hotel.auth_service.Entity.AuthUserEntity;
import com.hotel.auth_service.Entity.ClientAccountEntity;
import com.hotel.auth_service.Services.AuthService;
import com.hotel.auth_service.Services.ClientAccountService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.servlet.http.HttpServletRequest;

@RequestMapping("/api/v2") 
@ResponseBody 
@RestController
public class AdminController {
    @Autowired 
    AuthService authService;

    @Autowired
    ClientAccountService clientAccountService;

    @GetMapping("superauth/getusers")
    public List<UserDetailsDTO> getUserList(){
        return authService.getUserList();
    }

    @PostMapping("superauth/registration")
    public AuthUserEntity registration(@RequestBody UserMaserModel userMaserModel, HttpServletRequest request) {
        AuthUserEntity user = authService.registerUserByAdmin(userMaserModel);
         
        return user;
    }

     @PostMapping("superauth/saveClient")
    public ClientAccountEntity saveClient(@RequestBody ClientAccountDTO reqDto, HttpServletRequest request) {
       return clientAccountService.SaveNewClient(reqDto);
    }
}
