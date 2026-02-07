package com.java25.controller;

import com.java25.dto.CreateClientRequestDTO;
import com.java25.dto.CreateClientResponseDTO;
import com.java25.entity.Client;
import com.java25.service.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping
    public List<Client> getAllClient(){
        return clientService.getAllClient();
    }

}
