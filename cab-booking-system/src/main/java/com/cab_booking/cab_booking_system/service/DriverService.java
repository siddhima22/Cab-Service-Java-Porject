package com.cab_booking.cab_booking_system.service;
import com.cab_booking.cab_booking_system.entity.Driver;
import com.cab_booking.cab_booking_system.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cab_booking.cab_booking_system.exception.DriverNotFoundException;

import java.util.List;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    public Driver saveDriver(Driver driver) {
        return driverRepository.save(driver);
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver getDriverById(Long id) {

        return driverRepository.findById(id)
                .orElseThrow(() ->
                        new DriverNotFoundException(
                                "Driver not found with id: " + id));
    }

    public void deleteDriver(Long id) {

        Driver driver = driverRepository.findById(id)
                .orElseThrow(() ->
                        new DriverNotFoundException(
                                "Driver not found with id: " + id));

        driverRepository.delete(driver);
    }

    public Driver updateDriver(Long id, Driver updatedDriver) {
        Driver driver = driverRepository.findById(id)
                .orElseThrow(() ->
                        new DriverNotFoundException(
                                "Driver not found with id: " + id));

        driver.setName(updatedDriver.getName());
        driver.setVehicleNumber(updatedDriver.getVehicleNumber());
        driver.setAvailable(updatedDriver.isAvailable());

        return driverRepository.save(driver);
    }

}
