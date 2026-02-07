package com.java25.dto;

import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CreateClientResponseDTO {
    private Long clientId;
    private String message;

}
