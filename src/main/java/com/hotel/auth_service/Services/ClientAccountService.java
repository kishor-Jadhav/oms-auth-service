 
package com.hotel.auth_service.Services;
import org.springframework.stereotype.Service;

import com.hotel.auth_service.DTO.ClientAccountDTO;
import com.hotel.auth_service.Entity.ClientAccountEntity;

@Service 
public interface ClientAccountService {
    public ClientAccountEntity getClientAccountDetails(String clientName);

    ClientAccountEntity SaveNewClient(ClientAccountDTO dto);
}
