 package com.hotel.auth_service.Impl;
import org.springframework.beans.factory.annotation.Autowired;

import com.hotel.auth_service.DTO.ClientAccountDTO;
import com.hotel.auth_service.Entity.ClientAccountEntity;
import com.hotel.auth_service.Repositories.ClientAccountRepo;
import com.hotel.auth_service.Services.ClientAccountService;
import org.springframework.stereotype.Service;

 @Service
public class ClientAccountImpl implements ClientAccountService {
    @Autowired 
    ClientAccountRepo clientAccountRepo;
	
	@Override
	public ClientAccountEntity getClientAccountDetails(String clientName) {
		 return clientAccountRepo.findByClientName(clientName);
	}

	@Override
	public ClientAccountEntity SaveNewClient (ClientAccountDTO dto) {
		ClientAccountEntity entity = new ClientAccountEntity();
		entity.setClientName(dto.getClientName());
		clientAccountRepo.save(entity);
		 return entity;
	}


    
}
