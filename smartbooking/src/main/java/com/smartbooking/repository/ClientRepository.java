package com.smartbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartbooking.domain.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
