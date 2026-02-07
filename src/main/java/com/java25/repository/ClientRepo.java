package com.java25.repository;

import com.java25.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepo extends JpaRepository<Client, Long> {
    Optional<Client> findByClientName (String clientName ) ;

//    List<Client> findByApproveFlag (Integer approveFlag );

}
