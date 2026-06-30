package com.cab_booking.cab_booking_system.controller;

import com.cab_booking.cab_booking_system.entity.Driver;
import com.cab_booking.cab_booking_system.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;

    @PostMapping
    public Driver addDriver(@Valid @RequestBody Driver driver) {
        return driverService.saveDriver(driver);
    }

    @GetMapping
    public List<Driver> getDrivers() {
        return driverService.getAllDrivers();
    }

    @GetMapping("/{id}")
    public Driver getDriverById(@PathVariable Long id) {
        return driverService.getDriverById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
        return "Driver deleted successfully";
    }

    @PutMapping("/{id}")
    public Driver updateDriver(@Valid  @PathVariable Long id,
                           @RequestBody Driver driver) {
        return driverService.updateDriver(id,driver);
    }
}