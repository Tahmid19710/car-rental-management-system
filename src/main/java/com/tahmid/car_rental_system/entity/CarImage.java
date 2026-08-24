package com.tahmid.car_rental_system.entity;


import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "car_images")
public class CarImage {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long imageId;


    private String imageUrl;


    private Boolean primaryImage;



    @ManyToOne
    @JoinColumn(name = "car_id")
    private Car car;


}