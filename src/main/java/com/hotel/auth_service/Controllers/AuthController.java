package com.hotel.auth_service.Controllers;

import com.hotel.auth_service.DTO.LoginUserDTO;
import com.hotel.auth_service.DTO.UserDetailsDTO;
import com.hotel.auth_service.DTO.UserMaserModel;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.auth_service.Configurations.Security.JwtHelper;
import com.hotel.auth_service.DTO.AuthUserDTO;
import com.hotel.auth_service.Entity.AuthUserEntity;
import com.hotel.auth_service.ExceptionHandling.InvalidPasswordException;
import com.hotel.auth_service.ExceptionHandling.UserNotFoundException;
import com.hotel.auth_service.Services.AuthService;

import jakarta.servlet.http.HttpServletRequest;

 
@ResponseBody
@RequestMapping("/auth")
@RestController
public class AuthController {
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private JwtHelper helper;
    @Autowired
    AuthService authService;

     public AuthController(PasswordEncoder passwordEncoder){
             this.passwordEncoder = passwordEncoder;
     }
    @PostMapping("changepass")
    public String ChangePassword(@RequestBody LoginUserDTO userMaserModel) {
        AuthUserEntity user = authService.findByEmail(userMaserModel.getEmail());
        String passKey =authService.changePassword(user,userMaserModel.getPassword());
        String str ="Pass- "+ userMaserModel.getPassword() +" Auth key-" +passKey;
        return str;
    }
    @PostMapping("loginuser") //admin123
    public AuthUserDTO LoginUser(@RequestBody LoginUserDTO userMaserModel) {
        AuthUserEntity user = authService.findByEmail(userMaserModel.getEmail());
        AuthUserDTO authDTO = new AuthUserDTO();
        boolean isValidateUser= false;
        if (user != null) {
            boolean isPassMatch = passwordEncoder.matches(userMaserModel.getPassword(),user.getPassword());
            if(isPassMatch){
                isValidateUser = true;


                String token = this.helper.generateToken(user);
                authDTO.setValidateUser(isValidateUser);
                authDTO.setAuthToken(token);
                authService.setUserdetailsConfiguration(user);
                return authDTO;
            } else {
                throw new InvalidPasswordException("Password does not match");
            }

        } else {
            throw new UserNotFoundException("Email ID not found");
        }

    }

    @GetMapping("validate-token")
    public boolean validateToken(
            @RequestHeader(value = "Authorization", required = false) String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            return false;
        }

        String token = authorizationHeader.substring(7).trim();
        return authService.isValidateAuthToken(token);
    }

    

   

}
