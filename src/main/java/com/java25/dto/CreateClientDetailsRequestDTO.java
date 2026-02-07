package com.java25.dto;

import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CreateClientDetailsRequestDTO {
    private Long clientId;
    private String motherName;
    private String fatherName;
}
