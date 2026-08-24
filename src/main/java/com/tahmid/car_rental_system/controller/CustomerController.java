package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.service.BookingService;
import com.tahmid.car_rental_system.service.CarService;
import com.tahmid.car_rental_system.service.PaymentService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class CustomerController {



    private final BookingService bookingService;

    private final PaymentService paymentService;

    private final CarService carService;





    public CustomerController(

            BookingService bookingService,

            PaymentService paymentService,

            CarService carService

    ){

        this.bookingService = bookingService;

        this.paymentService = paymentService;

        this.carService = carService;

    }









    // =====================================
    // CUSTOMER DASHBOARD
    // =====================================


    @GetMapping("/customer")

    public String dashboard(

            HttpSession session,

            Model model

    ){



        User customer =

                (User) session.getAttribute("loggedUser");





        if(customer == null){

            return "redirect:/login";

        }







        // Logged customer information

        model.addAttribute(

                "customer",

                customer

        );









        // Customer bookings

        model.addAttribute(

                "bookings",

                bookingService.getBookingsByCustomer(

                        customer.getUserId()

                )

        );









        // Customer payments

        model.addAttribute(

                "payments",

                paymentService.getCustomerPayments(

                        customer.getUserId()

                )

        );









        // Available cars

        model.addAttribute(

                "cars",

                carService.getAvailableCars()

        );









        return "customer-dashboard";

    }


}