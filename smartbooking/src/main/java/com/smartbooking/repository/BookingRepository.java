package com.smartbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartbooking.domain.entities.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
