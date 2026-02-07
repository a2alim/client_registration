package com.java25.service;

import com.java25.dto.CreateClientRequestDTO;
import com.java25.dto.CreateClientResponseDTO;
import com.java25.entity.Client;

import java.util.List;

public interface ClientService {
    CreateClientResponseDTO createClient(CreateClientRequestDTO request);

    List<Client> getAllClient();

}
