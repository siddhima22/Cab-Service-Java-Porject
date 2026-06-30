package com.cab_booking.cab_booking_system.controller;

import com.cab_booking.cab_booking_system.entity.Ride;
import com.cab_booking.cab_booking_system.service.RideService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cab_booking.cab_booking_system.dto.RideRequestDTO;
import com.cab_booking.cab_booking_system.dto.RideResponseDTO;


import java.util.List;
@RestController
@RequestMapping("/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    @PostMapping
    public Ride addRide(@Valid @RequestBody Ride ride) {
        return rideService.saveRide(ride);
    }

//    @PostMapping("/book")
//    public Ride bookRide(@Valid  @RequestBody Ride ride) {
//        return rideService.bookRide(ride);
//    }

    @PostMapping("/book")
    public RideResponseDTO bookRide(
            @Valid @RequestBody RideRequestDTO request) {

        return rideService.bookRide(request);
    }

    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }

    @GetMapping("/{id}")
    public Ride getRideById(@PathVariable Long id) {
        return rideService.getRideById(id);
    }

    @PutMapping("/{id}")
    public Ride updateRide(@Valid  @PathVariable Long id,
                           @RequestBody Ride ride) {
        return rideService.updateRide(id, ride);
    }

    @DeleteMapping("/{id}")
    public String deleteRide(@PathVariable Long id) {
        rideService.deleteRide(id);
        return "Ride deleted successfully";
    }

    @PutMapping("/complete/{id}")
    public Ride completeRide(@PathVariable Long id) {
        return rideService.completeRide(id);
    }

    @GetMapping("/status/{status}")
    public List<Ride> getRidesByStatus(
            @PathVariable String status) {

        return rideService.getRidesByStatus(status);
    }

    @GetMapping("/user/{userId}")
    public List<Ride> getRidesByUser(
            @PathVariable Long userId) {

        return rideService.getRidesByUserId(userId);
    }

    @GetMapping("/driver/{driverId}")
    public List<Ride> getRidesByDriver(
            @PathVariable Long driverId) {

        return rideService.getRidesByDriverId(driverId);
    }

}