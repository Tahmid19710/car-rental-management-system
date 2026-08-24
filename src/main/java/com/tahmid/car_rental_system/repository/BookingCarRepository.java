package com.tahmid.car_rental_system.repository;


import com.tahmid.car_rental_system.entity.BookingCar;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;



@Repository
public interface BookingCarRepository extends JpaRepository<BookingCar, Long> {




    // Find BookingCar list by Booking ID

    List<BookingCar> findByBookingBookingId(

            Long bookingId

    );







    // Find BookingCar list by Car ID

    List<BookingCar> findByCarCarId(

            Long carId

    );







    // Find BookingCar list by Driver ID

    List<BookingCar> findByDriverUserId(

            Long driverId

    );



}