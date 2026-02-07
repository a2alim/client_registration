package com.java25.controller;

import com.java25.dto.CreateClientRequestDTO;
import com.java25.dto.CreateClientResponseDTO;
import com.java25.service.ClientService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/client")
public class ClientController {

    private ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    CreateClientResponseDTO createClient (@RequestBody CreateClientRequestDTO request){
        return clientService.createClient(request);
    }

}
