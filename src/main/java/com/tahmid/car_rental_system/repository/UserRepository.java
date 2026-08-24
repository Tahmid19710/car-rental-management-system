package com.tahmid.car_rental_system.repository;


import com.tahmid.car_rental_system.entity.User;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;



@Repository
public interface UserRepository extends JpaRepository<User, Long> {



    // Find user by email for login

    Optional<User> findByEmail(String email);





    // Filter users by role
    // ADMIN / DRIVER / CUSTOMER

    List<User> findByRole(String role);





    // Search user by name

    List<User> findByNameContainingIgnoreCase(String name);



}