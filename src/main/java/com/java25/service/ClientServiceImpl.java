package com.java25.service;

import com.java25.dto.CreateClientRequestDTO;
import com.java25.dto.CreateClientResponseDTO;
import com.java25.entity.Client;
import com.java25.repository.ClientRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {
    private ClientRepo clientRepo;

    public ClientServiceImpl(ClientRepo clientRepo) {
        this.clientRepo = clientRepo;
    }

    @Override
    public CreateClientResponseDTO createClient(CreateClientRequestDTO request) {

        Client client = new Client();
        client.setClientName(request.getClientName());

        Client savedClient = clientRepo.save(client);
        return new CreateClientResponseDTO(savedClient.getClientId(), "Client created successfully");
    }

    public List<Client> getAllClient(){
        return clientRepo.findAll();
    }
}
