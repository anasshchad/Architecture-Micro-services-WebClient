package com.example.Service_Client.repositories;

import com.example.Service_Client.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}