package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.BookingCar;
import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.service.BookingCarService;
import com.tahmid.car_rental_system.service.BookingService;
import com.tahmid.car_rental_system.service.CarService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.*;



@Controller
public class BookingController {



    private final BookingService bookingService;

    private final BookingCarService bookingCarService;

    private final CarService carService;





    public BookingController(

            BookingService bookingService,

            BookingCarService bookingCarService,

            CarService carService

    ){

        this.bookingService = bookingService;

        this.bookingCarService = bookingCarService;

        this.carService = carService;

    }









    // =====================================
    // CREATE BOOKING PAGE
    // =====================================


    @GetMapping("/bookings/create/{carId}")

    public String createBookingPage(

            @PathVariable Long carId,

            Model model,

            HttpSession session

    ){



        User customer =

                (User) session.getAttribute("loggedUser");





        if(customer == null){

            return "redirect:/login";

        }







        Car car =

                carService.getCarById(carId);







        if(car == null){

            return "redirect:/cars";

        }







        // Block unavailable car


        if(Boolean.FALSE.equals(car.getAvailability())){


            return "redirect:/cars";


        }







        Booking booking = new Booking();







        booking.setTotalAmount(

                car.getPricePerDay()

        );







        booking.setPaidAmount(0.0);




        booking.setDueAmount(

                car.getPricePerDay()

        );







        booking.setStatus(

                "PENDING"

        );







        model.addAttribute(

                "booking",

                booking

        );







        model.addAttribute(

                "car",

                car

        );







        return "create-booking";


    }









    // =====================================
    // SAVE BOOKING
    // =====================================


    @PostMapping("/bookings/save")

    public String saveBooking(

            @ModelAttribute Booking booking,

            @RequestParam Long carId,

            HttpSession session

    ){



        User customer =

                (User) session.getAttribute("loggedUser");







        if(customer == null){

            return "redirect:/login";

        }








        Car car =

                carService.getCarById(carId);







        if(car == null){

            return "redirect:/cars";

        }








        // Check availability


        if(Boolean.FALSE.equals(car.getAvailability())){


            return "redirect:/cars";


        }









        // Always take amount from database


        booking.setTotalAmount(

                car.getPricePerDay()

        );









        // Generate booking code


        if(booking.getBookingCode()==null ||

                booking.getBookingCode().isEmpty()){


            booking.setBookingCode(

                    "BOOK-" + System.currentTimeMillis()

            );


        }









        // Default status


        booking.setStatus(

                "PENDING"

        );









        // Payment calculation


        Double paid =

                booking.getPaidAmount();







        if(paid == null){

            paid = 0.0;

        }







        if(paid < 0){

            paid = 0.0;

        }







        if(paid > booking.getTotalAmount()){


            paid = booking.getTotalAmount();


        }








        booking.setPaidAmount(

                paid

        );









        Double due =

                booking.getTotalAmount()

                        -

                        paid;







        booking.setDueAmount(

                due

        );









        // Save Booking


        Booking savedBooking =

                bookingService.createBooking(

                        booking,

                        customer.getUserId()

                );









        // Connect Car With Booking


        BookingCar bookingCar =

                new BookingCar();








        bookingCar.setPrice(

                car.getPricePerDay()

        );








        bookingCarService.addCarToBooking(

                bookingCar,

                savedBooking.getBookingId(),

                carId

        );









        return "redirect:/customer/bookings";


    }




}