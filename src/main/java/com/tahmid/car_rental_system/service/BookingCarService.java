package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.BookingCar;

import java.util.List;



public interface BookingCarService {



    // Add car to booking

    BookingCar addCarToBooking(

            BookingCar bookingCar,

            Long bookingId,

            Long carId

    );







    // Get all booking cars

    List<BookingCar> getAllBookingCars();







    // Get booking car by id

    BookingCar getBookingCarById(

            Long id

    );







    // Get cars by booking id

    List<BookingCar> getCarsByBookingId(

            Long bookingId

    );







    // Get bookings by car id

    List<BookingCar> getBookingCarsByCarId(

            Long carId

    );







    // Get trips by driver id

    List<BookingCar> getBookingCarsByDriverId(

            Long driverId

    );







    // Delete assigned car

    void deleteBookingCar(

            Long id

    );



}