package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.service.CarService;
import com.tahmid.car_rental_system.service.BookingService;
import com.tahmid.car_rental_system.service.PaymentService;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class HomeController {



    private final CarService carService;

    private final BookingService bookingService;

    private final PaymentService paymentService;



    public HomeController(
            CarService carService,
            BookingService bookingService,
            PaymentService paymentService
    ){

        this.carService = carService;
        this.bookingService = bookingService;
        this.paymentService = paymentService;

    }




    @GetMapping("/")
    public String home(Model model){



        model.addAttribute(
                "cars",
                carService.getAllCars()
        );



        model.addAttribute(
                "bookings",
                bookingService.getAllBookings()
        );



        model.addAttribute(
                "payments",
                paymentService.getAllPayments()
        );



        return "index";

    }



}