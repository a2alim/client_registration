package com.java25.dto;

import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CreateClientDetailsResponseDTO {
    private Long clientId;
    private String message;

}
