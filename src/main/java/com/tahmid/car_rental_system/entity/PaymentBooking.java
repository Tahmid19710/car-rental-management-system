package com.tahmid.car_rental_system.entity;


import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "payment_bookings")
public class PaymentBooking {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentBookingId;



    // Payment reference
    @ManyToOne
    @JoinColumn(name = "payment_id")
    private Payment payment;



    // Booking reference
    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;



    private Double amount;


}