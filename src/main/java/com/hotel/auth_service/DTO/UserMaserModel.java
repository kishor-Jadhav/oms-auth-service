package com.hotel.auth_service.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserMaserModel {
     @JsonProperty("userName")
     String userName;
     @JsonProperty("userRole")
     String userRole;
     @JsonProperty("password")
     String password;
     @JsonProperty("email")
     String email;
     @JsonProperty("clientName")
     String clientName;

}
