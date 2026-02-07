package com.java25.dto;

import jakarta.persistence.Column;
import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CreateClientRequestDTO {
    private Long clientId;
    private String clientName;
    private String motherName;
    private String fatherName;

}
