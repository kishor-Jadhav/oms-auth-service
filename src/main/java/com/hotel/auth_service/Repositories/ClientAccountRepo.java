 package com.hotel.auth_service.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.auth_service.Entity.ClientAccountEntity;

 
@Repository 
public interface ClientAccountRepo extends JpaRepository<ClientAccountEntity,Long>{
ClientAccountEntity findByClientName(String clientName);
    
}  
