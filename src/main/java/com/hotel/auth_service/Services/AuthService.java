package com.hotel.auth_service.Services;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.hotel.auth_service.DTO.AuthUserDTO;
import com.hotel.auth_service.DTO.UserDetailsDTO;
import com.hotel.auth_service.DTO.UserMaserModel;
import com.hotel.auth_service.Entity.AuthUserEntity;

public interface AuthService extends UserDetailsService {
    AuthUserEntity findByEmail(String email);
    void setUserdetailsConfiguration(AuthUserEntity userMaser);

    String changePassword(AuthUserEntity userMaser, String newPass);
    AuthUserEntity registerUserByAdmin(UserMaserModel userMaserModel);
    List<UserDetailsDTO> getUserList();
    boolean isValidateAuthToken(String token);
}
