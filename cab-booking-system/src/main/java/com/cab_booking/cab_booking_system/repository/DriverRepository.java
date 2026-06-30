package com.cab_booking.cab_booking_system.repository;

import com.cab_booking.cab_booking_system.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver, Long> {

    Optional<Driver> findFirstByAvailableTrue();

}