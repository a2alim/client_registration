package com.java25.service;

import com.java25.dto.CreateClientDetailsRequestDTO;
import com.java25.dto.CreateClientDetailsResponseDTO;
import com.java25.dto.CreateClientRequestDTO;
import com.java25.dto.CreateClientResponseDTO;

public interface ClientDetailsService {
    CreateClientDetailsResponseDTO createClientDetails (CreateClientDetailsRequestDTO request);
}
