package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Booking;

import java.util.List;



public interface BookingService {





    // Create Booking

    Booking createBooking(

            Booking booking,

            Long customerId

    );







    // Get All Bookings

    List<Booking> getAllBookings();







    // Get Booking By ID

    Booking getBookingById(

            Long id

    );







    // Get Customer Bookings

    List<Booking> getBookingsByCustomer(

            Long customerId

    );







    // Delete Booking

    void deleteBooking(

            Long id

    );







    // Save Booking

    Booking saveBooking(

            Booking booking

    );







    // Assign Driver To Booking

    void assignDriver(

            Long bookingId,

            Long driverId

    );







    // Update Booking Status

    void updateBookingStatus(

            Long bookingId,

            String status

    );







    // Filter Booking By Status

    List<Booking> getBookingsByStatus(

            String status

    );







    // Search Booking By Code

    List<Booking> searchBookings(

            String keyword

    );



}