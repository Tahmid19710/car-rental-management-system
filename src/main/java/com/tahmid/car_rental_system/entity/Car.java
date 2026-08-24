package com.tahmid.car_rental_system.entity;


import jakarta.persistence.*;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonIgnore;



@Entity
@Data
@Table(name = "cars")
public class Car {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long carId;





    // ==========================
    // Car Information
    // ==========================


    private String name;


    private String model;


    @Column(unique = true)
    private String registrationNo;


    private Double pricePerDay;


    private String details;


    private String carType;









    // ==========================
    // Availability
    // ==========================


    // true = available
    // false = rented


    private Boolean availability = true;





    // AVAILABLE
    // RENTED
    // MAINTENANCE


    private String status = "AVAILABLE";









    // ==========================
    // Car Owner
    // ==========================


    @ManyToOne(fetch = FetchType.EAGER)

    @JoinColumn(name = "owner_id")

    @JsonIgnore

    private User owner;









    // ==========================
    // Assigned Driver
    // ==========================


    @ManyToOne(fetch = FetchType.EAGER)

    @JoinColumn(name = "driver_id")

    @JsonIgnore

    private User driver;





}