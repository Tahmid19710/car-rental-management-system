package com.tahmid.car_rental_system.repository;


import com.tahmid.car_rental_system.entity.Car;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;



@Repository
public interface CarRepository extends JpaRepository<Car, Long> {



    // Find cars assigned to driver

    List<Car> findByDriverUserId(Long driverId);





    // Search car by name

    List<Car> findByNameContainingIgnoreCase(String name);





    // Filter car by status

    List<Car> findByStatus(String status);





    // Find available cars

    List<Car> findByAvailabilityTrue();



}