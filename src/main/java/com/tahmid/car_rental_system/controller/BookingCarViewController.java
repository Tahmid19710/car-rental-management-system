package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.BookingCar;

import com.tahmid.car_rental_system.service.BookingCarService;
import com.tahmid.car_rental_system.service.BookingService;
import com.tahmid.car_rental_system.service.CarService;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class BookingCarViewController {



    private final BookingCarService bookingCarService;

    private final BookingService bookingService;

    private final CarService carService;




    public BookingCarViewController(
            BookingCarService bookingCarService,
            BookingService bookingService,
            CarService carService
    ){

        this.bookingCarService = bookingCarService;
        this.bookingService = bookingService;
        this.carService = carService;

    }







    // Open Add Booking Car Page

    @GetMapping("/booking-cars/add")
    public String addBookingCarPage(Model model){



        model.addAttribute(
                "bookingCar",
                new BookingCar()
        );



        model.addAttribute(
                "bookings",
                bookingService.getAllBookings()
        );



        model.addAttribute(
                "cars",
                carService.getAllCars()
        );



        return "add-booking-car";

    }









    // Save Car To Booking

    @PostMapping("/booking-cars/save")
    public String saveBookingCar(


            @RequestParam Long bookingId,


            @RequestParam Long carId,


            @RequestParam Double price,


            @RequestParam String status


    ){



        BookingCar bookingCar = new BookingCar();



        bookingCar.setPrice(price);


        bookingCar.setStatus(status);




        bookingCarService.addCarToBooking(

                bookingCar,

                bookingId,

                carId

        );



        return "redirect:/bookings";

    }



}