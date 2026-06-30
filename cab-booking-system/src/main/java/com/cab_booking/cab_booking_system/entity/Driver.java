package com.cab_booking.cab_booking_system.entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.*;

@Entity
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private boolean available;
    @NotBlank(message = "Driver name cannot be empty")
    private String name;

    @NotBlank(message = "Vehicle number cannot be empty")
    private String vehicleNumber;

    public Driver() {
    }

    public Driver(Long id, String name, String vehicleNumber, boolean available) {
        this.id = id;
        this.name = name;
        this.vehicleNumber = vehicleNumber;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}