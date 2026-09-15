package com.hotel.auth_service.DTO;

import lombok.*;
@NoArgsConstructor 
@AllArgsConstructor
@ToString
@Getter
@Setter
@Data 
public class UserDetailsDTO {
     String userName;

     String password;
     String email;
}
