package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.User;

import java.util.List;



public interface UserService {



    // ==========================
    // Save / Create User
    // ==========================

    User saveUser(

            User user

    );









    // ==========================
    // Get All Users
    // ==========================

    List<User> getAllUsers();









    // ==========================
    // Get User By ID
    // ==========================

    User getUserById(

            Long id

    );









    // ==========================
    // Login
    // ==========================

    User login(

            String email,

            String password

    );









    // ==========================
    // Delete User
    // ==========================

    void deleteUser(

            Long id

    );









    // ==========================
    // Search User By Name
    // ==========================

    List<User> searchUsers(

            String keyword

    );









    // ==========================
    // Filter User By Role
    // ADMIN / DRIVER / CUSTOMER
    // ==========================

    List<User> getUsersByRole(

            String role

    );









    // ==========================
    // Update Profile
    // ==========================

    User updateProfile(

            Long id,

            User user

    );









    // ==========================
    // Change Password
    // ==========================

    void changePassword(

            Long id,

            String password

    );



}