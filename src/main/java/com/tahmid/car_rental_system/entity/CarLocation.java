package com.tahmid.car_rental_system.entity;


import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "car_locations")
public class CarLocation {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long locationId;


    private String locationName;


    private Double latitude;


    private Double longitude;


    private Integer sequenceNo;



    @ManyToOne
    @JoinColumn(name = "car_id")
    private Car car;


}