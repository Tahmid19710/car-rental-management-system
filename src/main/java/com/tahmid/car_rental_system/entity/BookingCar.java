package com.tahmid.car_rental_system.entity;


import jakarta.persistence.*;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonIgnore;



@Entity
@Data
@Table(name = "booking_cars")
public class BookingCar {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingCarId;







    // ==========================
    // Booking Relation
    // ==========================


    @ManyToOne(fetch = FetchType.EAGER)

    @JoinColumn(name = "booking_id")

    @JsonIgnore

    private Booking booking;









    // ==========================
    // Car Relation
    // ==========================


    @ManyToOne(fetch = FetchType.EAGER)

    @JoinColumn(name = "car_id")

    private Car car;









    // ==========================
    // Driver Relation
    // ==========================


    @ManyToOne(fetch = FetchType.EAGER)

    @JoinColumn(name = "driver_id")

    private User driver;









    // ==========================
    // Rental Price
    // ==========================


    private Double price = 0.0;









    // ==========================
    // Status
    // ==========================


    // PENDING / CONFIRMED / COMPLETED

    private String status = "PENDING";



}