package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Booking;

import java.util.List;



public interface CustomerService {



    // Get bookings of a customer

    List<Booking> getCustomerBookings(Long customerId);



}