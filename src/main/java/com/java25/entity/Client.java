package com.java25.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "MREG_CLIENT")
@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue( strategy = GenerationType.SEQUENCE, generator="client_seq")
    @Column(name="CLIENT_ID")
    private Long clientId;

    @Column (name="CLIENT_NAME")
    private String clientName;


// One -to -One relationship with ClientDetails
//@OneToOne ( mappedBy="client",
//cascade = CascadeType.ALL ,
//fetch = FetchType.LAZY )
//private ClientDetails clientDetails ;
//
//// One -to - Many relationship with Address
// @OneToMany ( mappedBy = " client ",
// cascade = CascadeType . ALL ,
// fetch = FetchType . LAZY )
//private List < Address > addresses = new ArrayList < >() ;
//
// // One -to - Many relationship with Account
// @OneToMany ( mappedBy = " client ",
// cascade = CascadeType . ALL ,
// fetch = FetchType . LAZY )
// private List < Account > accounts = new ArrayList < >() ;

}
