package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Booking;

import com.tahmid.car_rental_system.repository.BookingRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class CustomerServiceImpl implements CustomerService {



    private final BookingRepository bookingRepository;





    public CustomerServiceImpl(

            BookingRepository bookingRepository

    ){

        this.bookingRepository = bookingRepository;

    }









    // Get customer bookings

    @Override
    public List<Booking> getCustomerBookings(

            Long customerId

    ){


        return bookingRepository.findByCustomerUserId(
                customerId
        );


    }



}