package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.entity.Booking;


import java.util.List;



public interface DriverService {



    // Get cars assigned to driver

    List<Car> getAssignedCars(

            Long driverId

    );







    // Get trips assigned to driver

    List<Booking> getDriverTrips(

            Long driverId

    );







    // Update trip status

    void updateTripStatus(

            Long bookingId,

            String status

    );



}