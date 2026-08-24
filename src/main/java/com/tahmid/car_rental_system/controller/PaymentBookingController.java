package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.PaymentBooking;
import com.tahmid.car_rental_system.service.PaymentBookingService;


import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/payment-bookings")
public class PaymentBookingController {



    private final PaymentBookingService paymentBookingService;



    public PaymentBookingController(
            PaymentBookingService paymentBookingService
    ){

        this.paymentBookingService = paymentBookingService;

    }



    // Connect payment with booking
    // Example:
    // POST /api/payment-bookings/1/1
    //
    // paymentId = 1
    // bookingId = 1

    @PostMapping("/{paymentId}/{bookingId}")
    public PaymentBooking addPaymentBooking(
            @RequestBody PaymentBooking paymentBooking,
            @PathVariable Long paymentId,
            @PathVariable Long bookingId
    ){

        return paymentBookingService.addPaymentToBooking(
                paymentBooking,
                paymentId,
                bookingId
        );

    }



    @GetMapping
    public List<PaymentBooking> getAll(){

        return paymentBookingService.getAllPaymentBookings();

    }


}