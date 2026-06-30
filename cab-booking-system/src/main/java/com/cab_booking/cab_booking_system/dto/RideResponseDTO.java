package com.cab_booking.cab_booking_system.dto;

public class RideResponseDTO {

    private Long rideId;
    private String pickupLocation;
    private String dropLocation;
    private double fare;
    private String status;

    private String userName;

    private String driverName;
    private String vehicleNumber;

    public RideResponseDTO() {
    }

    public RideResponseDTO(Long rideId,
                           String pickupLocation,
                           String dropLocation,
                           double fare,
                           String status,
                           String userName,
                           String driverName,
                           String vehicleNumber) {

        this.rideId = rideId;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.fare = fare;
        this.status = status;
        this.userName = userName;
        this.driverName = driverName;
        this.vehicleNumber = vehicleNumber;
    }

    public Long getRideId() {
        return rideId;
    }

    public void setRideId(Long rideId) {
        this.rideId = rideId;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
}