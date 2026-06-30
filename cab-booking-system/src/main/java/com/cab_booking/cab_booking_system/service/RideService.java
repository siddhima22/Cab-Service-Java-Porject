package com.cab_booking.cab_booking_system.service;

import com.cab_booking.cab_booking_system.dto.RideRequestDTO;
import com.cab_booking.cab_booking_system.dto.RideResponseDTO;
import com.cab_booking.cab_booking_system.entity.Ride;
import com.cab_booking.cab_booking_system.exception.UserNotFoundException;
import com.cab_booking.cab_booking_system.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cab_booking.cab_booking_system.repository.DriverRepository;
import com.cab_booking.cab_booking_system.entity.Driver;
import com.cab_booking.cab_booking_system.repository.UserRepository;
import com.cab_booking.cab_booking_system.entity.User;

import com.cab_booking.cab_booking_system.exception.RideNotFoundException;


import java.util.List;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private UserRepository userRepository;

    public RideResponseDTO bookRide(RideRequestDTO request) {

        Driver driver = driverRepository
                .findFirstByAvailableTrue()
                .orElseThrow(() ->
                        new RuntimeException("No drivers available"));

        driver.setAvailable(false);
        driverRepository.save(driver);

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: "
                                        + request.getUserId()));

        Ride ride = new Ride();

        ride.setPickupLocation(request.getPickupLocation());
        ride.setDropLocation(request.getDropLocation());
        ride.setFare(request.getFare());

        ride.setStatus("BOOKED");
        ride.setUser(user);
        ride.setDriver(driver);

        Ride savedRide = rideRepository.save(ride);

        return new RideResponseDTO(

                savedRide.getId(),

                savedRide.getPickupLocation(),

                savedRide.getDropLocation(),

                savedRide.getFare(),

                savedRide.getStatus(),

                savedRide.getUser().getName(),

                savedRide.getDriver().getName(),

                savedRide.getDriver().getVehicleNumber()

        );
    }

    public Ride saveRide(Ride ride) {
        return rideRepository.save(ride);
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    public Ride getRideById(Long id) {
        return rideRepository.findById(id)
                .orElseThrow(() ->
                        new RideNotFoundException(
                                "Ride not found with id: " + id));
    }


    public Ride updateRide(Long id, Ride updatedRide) {

        Ride ride = rideRepository.findById(id)
                .orElseThrow(() ->
                        new RideNotFoundException(
                                "Ride not found with id: " + id));

            ride.setPickupLocation(updatedRide.getPickupLocation());
            ride.setDropLocation(updatedRide.getDropLocation());
            ride.setFare(updatedRide.getFare());
            ride.setStatus(updatedRide.getStatus());
            ride.setUser(updatedRide.getUser());
            ride.setDriver(updatedRide.getDriver());

            return rideRepository.save(ride);

    }

    public void deleteRide(Long id) {
        rideRepository.deleteById(id);
    }

    public Ride completeRide(Long rideId) {

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() ->
                        new RideNotFoundException("Ride not found with id: " + rideId));

        ride.setStatus("COMPLETED");

        Driver driver = ride.getDriver();

        driver.setAvailable(true);
        driverRepository.save(driver);

        return rideRepository.save(ride);
    }
    public List<Ride> getRidesByStatus(String status) {
        return rideRepository.findByStatus(status);
    }

    public List<Ride> getRidesByUserId(Long userId) {
        return rideRepository.findByUserId(userId);
    }

    public List<Ride> getRidesByDriverId(Long driverId) {
        return rideRepository.findByDriverId(driverId);
    }
}