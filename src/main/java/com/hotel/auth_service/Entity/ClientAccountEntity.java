package com.hotel.auth_service.Entity;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*; 
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity 
@Table (name = "client_account_master")
public class ClientAccountEntity {
     @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long clientAccountId;
    String clientName;
    @OneToMany (mappedBy = "ClientDetails", cascade = CascadeType.ALL)
    List<AuthUserEntity> userDetails = new ArrayList<>();
}
