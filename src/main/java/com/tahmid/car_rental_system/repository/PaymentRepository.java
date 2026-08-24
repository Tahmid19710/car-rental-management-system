package com.tahmid.car_rental_system.repository;


import com.tahmid.car_rental_system.entity.Payment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;



@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {




    // Find all payments by customer id

    List<Payment> findByCustomerUserId(

            Long customerId

    );








    // Find all payments by booking id

    List<Payment> findByBookingBookingId(

            Long bookingId

    );








    // Filter payments by status

    List<Payment> findByStatus(

            String status

    );








    // Search payment by transaction id

    List<Payment> findByTransactionIdContainingIgnoreCase(

            String keyword

    );



}