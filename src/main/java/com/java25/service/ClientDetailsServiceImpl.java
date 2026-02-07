package com.java25.service;

import com.java25.dto.CreateClientDetailsRequestDTO;
import com.java25.dto.CreateClientDetailsResponseDTO;
import com.java25.dto.CreateClientResponseDTO;
import com.java25.entity.Client;
import com.java25.entity.ClientDetails;
import com.java25.repository.ClientDetailsRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ClientDetailsServiceImpl implements ClientDetailsService {
    private ClientDetailsRepo clientDtlRepo;

    public ClientDetailsServiceImpl(ClientDetailsRepo clientDtlRepo) {
        this.clientDtlRepo = clientDtlRepo;
    }


    @Override
    public CreateClientDetailsResponseDTO createClientDetails(CreateClientDetailsRequestDTO request) {

        ClientDetails clientDtl = new ClientDetails();
        clientDtl.setClientId(request.getClientId());
        clientDtl.setFatherName(request.getFatherName());
        clientDtl.setMotherName(request.getMotherName());

        ClientDetails savedClient = clientDtlRepo.save(clientDtl);
        return new CreateClientDetailsResponseDTO(savedClient.getClientId(), "Client details added successfully");
    }
}
