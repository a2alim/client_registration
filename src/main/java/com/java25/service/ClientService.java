package com.java25.service;

import com.java25.dto.CreateClientRequestDTO;
import com.java25.dto.CreateClientResponseDTO;

public interface ClientService {
    CreateClientResponseDTO createClient(CreateClientRequestDTO request);
}
