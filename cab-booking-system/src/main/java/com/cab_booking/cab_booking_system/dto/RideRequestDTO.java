package com.cab_booking.cab_booking_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class RideRequestDTO {

    private Long userId;

    @NotBlank(message = "Pickup location cannot be empty")
    private String pickupLocation;

    @NotBlank(message = "Drop location cannot be empty")
    private String dropLocation;

    @Positive(message = "Fare must be greater than zero")
    private double fare;

    public RideRequestDTO() {
    }

    public RideRequestDTO(Long userId,
                          String pickupLocation,
                          String dropLocation,
                          double fare) {

        this.userId = userId;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.fare = fare;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(String dropLocation) {
        this.dropLocation = dropLocation;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }
}