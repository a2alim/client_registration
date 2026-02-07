package com.java25.repository;

import com.java25.entity.Client;
import com.java25.entity.ClientDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientDetailsRepo extends JpaRepository<ClientDetails, Long> {
//    Optional<Client> findByClientName (String clientName ) ;

//    List<Client> findByApproveFlag (Integer approveFlag );

}
