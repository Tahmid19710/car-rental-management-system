package com.tahmid.car_rental_system.entity;


import jakarta.persistence.*;
import lombok.Data;



@Entity
@Data
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = "email"
                )
        }
)
public class User {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;





    // National ID

    private String nid;





    // User Name

    @Column(nullable = false)
    private String name;





    // Phone Number

    private String phone;





    // Login Email

    @Column(
            nullable = false,
            unique = true
    )
    private String email;





    // Login Password

    @Column(nullable = false)
    private String password;





    // Driver License Number

    private String licenseNo;





    // ADMIN / DRIVER / CUSTOMER

    @Column(nullable = false)
    private String role;





    // User Address

    private String address;



}