package com.tahmid.car_rental_system.entity;


import jakarta.persistence.*;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;



@Entity
@Data
@Table(name = "payments")
public class Payment {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;





    // ==============================
    // Transaction Information
    // ==============================


    @Column(unique = true)
    private String transactionId;









    // ==============================
    // Payment Calculation
    // ==============================


    // Full booking amount

    private Double totalAmount = 0.0;





    // This transaction paid amount

    private Double paidAmount = 0.0;





    // Remaining amount

    private Double dueAmount = 0.0;









    // ==============================
    // Payment Details
    // ==============================


    // BKASH / NAGAD / CARD / CASH

    private String paymentMethod;





    // FULL / ADVANCE

    private String paymentType = "FULL";





    // PENDING / PARTIAL / PAID

    private String status = "PENDING";





    // Payment time

    private LocalDateTime paidAt;









    // ==============================
    // Booking Relation
    // ==============================


    @ManyToOne(fetch = FetchType.EAGER)

    @JoinColumn(name = "booking_id")

    private Booking booking;









    // ==============================
    // Customer Relation
    // ==============================


    @ManyToOne(fetch = FetchType.EAGER)

    @JoinColumn(name = "customer_id")

    private User customer;





}