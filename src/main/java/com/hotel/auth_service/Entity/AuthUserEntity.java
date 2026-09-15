package com.hotel.auth_service.Entity;


import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*; 
import lombok.*;
@Getter 
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "authUsermaster")
 
public class AuthUserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long userId;
    String userName;
    String authUserName;
    @Column(length = 60)
    String password;
    String email;
    String language;
    String userAdminKeys;
    String accountName;
    boolean enabled;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_access_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @ToString.Exclude // Prevents circular reference iss
    @EqualsAndHashCode.Exclude
    Set<AuthUserRoles> roles = new HashSet<>()  ;
    @ManyToOne()
    @JoinColumn(name="client_id") 
    ClientAccountEntity ClientDetails;
}
