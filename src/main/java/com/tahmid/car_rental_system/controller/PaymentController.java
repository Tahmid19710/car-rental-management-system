package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.Payment;
import com.tahmid.car_rental_system.service.PaymentService;


import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/payments")
public class PaymentController {



    private final PaymentService paymentService;



    public PaymentController(

            PaymentService paymentService

    ){

        this.paymentService = paymentService;

    }









    // =====================================
    // CREATE PAYMENT API
    // =====================================


    @PostMapping("/{bookingId}/{customerId}")

    public Payment createPayment(

            @RequestBody Payment payment,

            @PathVariable Long bookingId,

            @PathVariable Long customerId

    ){


        return paymentService.createPayment(

                payment,

                bookingId,

                customerId

        );

    }









    // =====================================
    // GET ALL PAYMENTS
    // =====================================


    @GetMapping

    public List<Payment> getAllPayments(){


        return paymentService.getAllPayments();

    }









    // =====================================
    // GET PAYMENT BY ID
    // =====================================


    @GetMapping("/{id}")

    public Payment getPaymentById(

            @PathVariable Long id

    ){


        return paymentService.getPaymentById(id);

    }









    // =====================================
    // CUSTOMER PAYMENT LIST
    // =====================================


    @GetMapping("/customer/{customerId}")

    public List<Payment> getCustomerPayments(

            @PathVariable Long customerId

    ){


        return paymentService.getCustomerPayments(customerId);

    }









    // =====================================
    // BOOKING PAYMENT LIST
    // =====================================


    @GetMapping("/booking/{bookingId}")

    public List<Payment> getBookingPayments(

            @PathVariable Long bookingId

    ){


        return paymentService.getBookingPayments(bookingId);

    }









    // =====================================
    // DELETE PAYMENT
    // =====================================


    @DeleteMapping("/{id}")

    public String deletePayment(

            @PathVariable Long id

    ){


        paymentService.deletePayment(id);


        return "Payment deleted successfully";

    }


}