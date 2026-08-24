package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.service.CarService;

import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/cars")
public class CarController {


    private final CarService carService;



    public CarController(CarService carService) {

        this.carService = carService;

    }



    // Create car without owner
    @PostMapping
    public Car createCar(@RequestBody Car car) {

        return carService.saveCar(car);

    }



    // Create car with owner
    // Example: POST /api/cars/1
    // 1 = owner id
    @PostMapping("/{ownerId}")
    public Car createCarWithOwner(
            @RequestBody Car car,
            @PathVariable Long ownerId
    ) {

        return carService.saveCarWithOwner(car, ownerId);

    }



    // Assign driver to car
    // Example: PUT /api/cars/1/driver/2
    // Car ID = 1
    // Driver ID = 2
    @PutMapping("/{carId}/driver/{driverId}")
    public Car assignDriver(
            @PathVariable Long carId,
            @PathVariable Long driverId
    ) {

        return carService.assignDriver(carId, driverId);

    }



    // Get all cars
    @GetMapping
    public List<Car> getAllCars() {

        return carService.getAllCars();

    }



    // Get car by id
    @GetMapping("/{id}")
    public Car getCarById(
            @PathVariable Long id
    ) {

        return carService.getCarById(id);

    }



    // Delete car
    @DeleteMapping("/{id}")
    public String deleteCar(
            @PathVariable Long id
    ) {

        carService.deleteCar(id);

        return "Car deleted successfully";

    }

}