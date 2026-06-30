package com.cab_booking.cab_booking_system.repository;

import com.cab_booking.cab_booking_system.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {

    List<Ride> findByStatus(String status);

    List<Ride> findByUserId(Long userId);

    List<Ride> findByDriverId(Long driverId);
}