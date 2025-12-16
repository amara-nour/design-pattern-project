package com.smartbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartbooking.domain.entities.ServiceEntity;

public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
}
