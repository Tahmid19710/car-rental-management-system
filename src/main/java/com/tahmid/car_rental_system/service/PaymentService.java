package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Payment;

import java.util.List;



public interface PaymentService {





    // Create Payment

    Payment createPayment(

            Payment payment,

            Long bookingId,

            Long customerId

    );









    // Get All Payments

    List<Payment> getAllPayments();









    // Get Payment By ID

    Payment getPaymentById(

            Long id

    );









    // Get Payments By Customer

    List<Payment> getCustomerPayments(

            Long customerId

    );









    // Get Payments By Booking

    List<Payment> getBookingPayments(

            Long bookingId

    );









    // Filter Payments By Status

    List<Payment> getPaymentsByStatus(

            String status

    );









    // Search Payment By Transaction ID

    List<Payment> searchPayments(

            String keyword

    );









    // Delete Payment

    void deletePayment(

            Long id

    );



}