package com.tahmid.car_rental_system.entity;


import jakarta.persistence.*;
import lombok.Data;


import com.fasterxml.jackson.annotation.JsonIgnore;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



@Entity
@Data
@Table(name = "bookings")
public class Booking {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;





    // ==========================
    // Booking Information
    // ==========================


    @Column(unique = true)
    private String bookingCode;



    private LocalDateTime startDateTime;


    private LocalDateTime endDateTime;



    private String pickupLocation;


    private String dropLocation;









    // ==========================
    // Payment Calculation
    // ==========================


    private Double totalAmount = 0.0;


    private Double paidAmount = 0.0;


    private Double dueAmount = 0.0;









    // ==========================
    // Booking Status
    // ==========================


    // PENDING
    // CONFIRMED
    // CANCELLED
    // COMPLETED


    private String status = "PENDING";









    // ==========================
    // Customer Relation
    // ==========================


    @ManyToOne(fetch = FetchType.EAGER)

    @JoinColumn(name = "customer_id")

    @JsonIgnore

    private User customer;









    // ==========================
    // Driver Relation
    // ==========================


    @ManyToOne(fetch = FetchType.EAGER)

    @JoinColumn(name = "driver_id")

    @JsonIgnore

    private User driver;









    // ==========================
    // Booking Cars
    // ==========================


    @OneToMany(

            mappedBy = "booking",

            cascade = CascadeType.ALL,

            orphanRemoval = true,

            fetch = FetchType.EAGER

    )

    private List<BookingCar> bookingCars = new ArrayList<>();









    // ==========================
    // Payment Relation
    // ==========================


    @OneToMany(

            mappedBy = "booking",

            cascade = CascadeType.ALL,

            orphanRemoval = true,

            fetch = FetchType.EAGER

    )

    @JsonIgnore

    private List<Payment> payments = new ArrayList<>();





}