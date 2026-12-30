package com.hotel.auth_service.Impl;

import com.hotel.auth_service.DTO.AuthUserDTO;
import com.hotel.auth_service.DTO.UserDetailsDTO;
import com.hotel.auth_service.DTO.UserMaserModel;
import com.hotel.auth_service.Configurations.Security.JwtHelper;
import com.hotel.auth_service.Entity.AuthUserEntity;
import com.hotel.auth_service.Entity.AuthUserRoles;
import com.hotel.auth_service.Entity.ClientAccountEntity;
import com.hotel.auth_service.Repositories.AuthUserRepository;
import com.hotel.auth_service.Repositories.ClientAccountRepo;
import com.hotel.auth_service.Repositories.UserRoleRepository;
import com.hotel.auth_service.Services.AuthService;
import com.hotel.auth_service.Services.UserEmailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {
    private final AuthUserRepository authUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserEmailService userEmailService;
    private final JwtHelper jwtHelper;

    @Autowired
    UserRoleRepository userRoleRepository;

    @Autowired 
    ClientAccountRepo clientAccountRepo;

    public AuthServiceImpl(
            AuthUserRepository authUserRepository,
            PasswordEncoder passwordEncoder,
            UserEmailService userEmailService,
            JwtHelper jwtHelper
            ) {
        this.authUserRepository = authUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.userEmailService = userEmailService;
        this.jwtHelper = jwtHelper;
    }

    @Override
    public AuthUserEntity findByEmail(String email) {
        return authUserRepository.findByEmail(email).orElse(null);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AuthUserEntity user = authUserRepository.findByAuthUserName(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        String[] authorities = user.getRoles().stream()
                .map(role -> role.getRoleName())
                .toArray(String[]::new);

        return User.withUsername(user.getAuthUserName())
                .password(user.getPassword())
                .authorities(authorities)
                .disabled(!user.isEnabled())
                .build();
    }

    @Override
    public void setUserdetailsConfiguration(AuthUserEntity userMaster) {
        authUserRepository.save(userMaster);
    }

    @Override
    public String changePassword(AuthUserEntity userMaster, String newPassword) {
        String encodedPassword = passwordEncoder.encode(newPassword);
        userMaster.setPassword(encodedPassword);
        authUserRepository.save(userMaster);
        return encodedPassword;
    }

    @Override
    public AuthUserEntity registerUserByAdmin(UserMaserModel userMaserModel) {
        // 1. Fetch the Role Entity (already done correctly)
        AuthUserRoles userRoles = userRoleRepository.findByRoleName(userMaserModel.getUserRole())
                .orElseThrow(() -> new RuntimeException("Role not found"));
         ClientAccountEntity clientAccountDetails = clientAccountRepo.findByClientName(userMaserModel.getClientName());
                       
        Set<AuthUserRoles> roles = new HashSet<>();
          roles.add(userRoles);
        // 2. Prepare the User Entity
        AuthUserEntity userMaser = new AuthUserEntity();
        userMaser.setUserName(userMaserModel.getUserName());
        userMaser.setPassword(passwordEncoder.encode(userMaserModel.getPassword()));
        userMaser.setEmail(userMaserModel.getEmail());
        userMaser.setClientDetails(clientAccountDetails);
          userMaser.setRoles(roles);
        userMaser.setEnabled(true);  // explicitly enabling user (your choice)
       // userMaser.setDactive(false); // assuming user is active
      //  userMaser.setAppClientId(userMaserModel.getAppClientMaster().getAppClientId());
       // userMaser.setAppClientProjectId(userMaserModel.getAppClientProjectMaster().getAppClientProjectId());



        // 4. Save User with Roles
         authUserRepository.save(userMaser);
        userEmailService.sendRegistrationPassword(
            userMaser.getEmail(),
            userMaser.getUserName(),
            userMaserModel.getPassword());

        return userMaser;
    }
    @Override
    public List<UserDetailsDTO> getUserList(){
        List<AuthUserEntity> users = authUserRepository.findAll();
        List<UserDetailsDTO> userDetailsRes = new ArrayList<>();
        for(AuthUserEntity entity : users){
            UserDetailsDTO dto = new UserDetailsDTO();
            dto.setUserName(entity.getUserName());
            dto.setEmail(entity.getEmail());
            userDetailsRes.add(dto);
        }
        return userDetailsRes;
    }

    @Override
    public boolean isValidateAuthToken(String token){
        if (token == null || token.isBlank()) {
            return false;
        }

        try {
            String username = jwtHelper.getUsernameFromToken(token);
            UserDetails userDetails = loadUserByUsername(username);
            return jwtHelper.validateToken(token, userDetails);
        } catch (RuntimeException exception) {
            return false;
        }
    }

}