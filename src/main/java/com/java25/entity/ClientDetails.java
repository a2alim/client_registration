package com.java25.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name ="MREG_CLIENT_DETAILS")
@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ClientDetails {

    @Id
    @GeneratedValue( strategy = GenerationType.SEQUENCE, generator="client_seq")
    @Column(name="CLIENT_DETAILS_ID")
    private Long clientDetailsId;

    @Column(name="CLIENT_ID")
    private Long clientId;

    @Column (name="FATHER_NAME")
    private String fatherName ;

    @Column (name="MOTHER_NAME")
    private String motherName ;

}
