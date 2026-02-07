package com.java25.controller;

import com.java25.dto.CreateClientDetailsRequestDTO;
import com.java25.dto.CreateClientDetailsResponseDTO;
import com.java25.dto.CreateClientRequestDTO;
import com.java25.dto.CreateClientResponseDTO;
import com.java25.service.ClientDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/client-dtl")
public class ClientDetailsController {

    private ClientDetailsService clientDetailsService;

    public ClientDetailsController(ClientDetailsService clientDetailsService) {
        this.clientDetailsService = clientDetailsService;
    }


    @PostMapping
    CreateClientDetailsResponseDTO createClientDtl (@RequestBody CreateClientDetailsRequestDTO request){
        return clientDetailsService.createClientDetails(request);
    }

}
