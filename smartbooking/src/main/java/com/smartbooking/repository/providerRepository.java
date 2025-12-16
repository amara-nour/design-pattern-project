package com.smartbooking.repository;

import com.smartbooking.domain.entities.Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface providerRepository extends JpaRepository<Provider, Long> {
}
