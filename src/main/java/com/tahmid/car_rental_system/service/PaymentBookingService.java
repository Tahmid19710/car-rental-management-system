package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.PaymentBooking;

import java.util.List;


public interface PaymentBookingService {


    PaymentBooking addPaymentToBooking(
            PaymentBooking paymentBooking,
            Long paymentId,
            Long bookingId
    );


    List<PaymentBooking> getAllPaymentBookings();


}