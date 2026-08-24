package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Car;

import java.util.List;



public interface CarService {





    // Save Car

    Car saveCar(
            Car car
    );







    // Save Car With Owner

    Car saveCarWithOwner(

            Car car,

            Long ownerId

    );







    // Assign Driver To Car

    Car assignDriver(

            Long carId,

            Long driverId

    );







    // Get All Cars

    List<Car> getAllCars();







    // Get Car By ID

    Car getCarById(

            Long id

    );







    // Delete Car

    void deleteCar(

            Long id

    );







    // Update Car Status

    Car updateCarStatus(

            Long carId,

            String status

    );







    // Search Car By Name

    List<Car> searchCars(

            String keyword

    );







    // Filter Car By Status

    List<Car> getCarsByStatus(

            String status

    );







    // Get Available Cars

    List<Car> getAvailableCars();



}