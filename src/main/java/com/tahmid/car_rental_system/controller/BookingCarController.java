package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.BookingCar;
import com.tahmid.car_rental_system.service.BookingCarService;


import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/booking-cars")
public class BookingCarController {



    private final BookingCarService bookingCarService;




    public BookingCarController(
            BookingCarService bookingCarService
    ){

        this.bookingCarService = bookingCarService;

    }







    // Add car to booking
    // POST: /api/booking-cars/{bookingId}/{carId}

    @PostMapping("/{bookingId}/{carId}")
    public BookingCar addCar(
            @RequestBody BookingCar bookingCar,
            @PathVariable Long bookingId,
            @PathVariable Long carId
    ){


        return bookingCarService.addCarToBooking(
                bookingCar,
                bookingId,
                carId
        );

    }







    // Get all assigned cars

    @GetMapping
    public List<BookingCar> getAll(){


        return bookingCarService.getAllBookingCars();


    }







    // Get single booking car

    @GetMapping("/{id}")
    public BookingCar getById(
            @PathVariable Long id
    ){


        return bookingCarService.getBookingCarById(id);


    }







    // Delete assigned car

    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id
    ){


        bookingCarService.deleteBookingCar(id);


        return "Booking car deleted successfully";


    }



}