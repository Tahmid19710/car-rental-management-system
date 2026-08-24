package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.entity.Payment;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.service.BookingService;
import com.tahmid.car_rental_system.service.CarService;
import com.tahmid.car_rental_system.service.PaymentService;
import com.tahmid.car_rental_system.service.UserService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;


import java.util.Collections;
import java.util.List;



@Controller
public class AdminController {



    private final UserService userService;

    private final CarService carService;

    private final BookingService bookingService;

    private final PaymentService paymentService;





    public AdminController(

            UserService userService,

            CarService carService,

            BookingService bookingService,

            PaymentService paymentService

    ){

        this.userService = userService;

        this.carService = carService;

        this.bookingService = bookingService;

        this.paymentService = paymentService;

    }









    // =====================================
    // ADMIN DASHBOARD
    // =====================================


    @GetMapping("/admin")

    public String adminDashboard(

            HttpSession session,

            Model model

    ){



        User admin =

                (User) session.getAttribute("loggedUser");






        if(admin == null){

            return "redirect:/login";

        }







        if(admin.getRole()==null ||

                !admin.getRole()
                        .equalsIgnoreCase("ADMIN")){


            return "redirect:/login";

        }









        List<User> users =

                userService.getAllUsers();



        if(users == null){

            users = Collections.emptyList();

        }









        List<Car> cars =

                carService.getAllCars();



        if(cars == null){

            cars = Collections.emptyList();

        }









        List<Booking> bookings =

                bookingService.getAllBookings();



        if(bookings == null){

            bookings = Collections.emptyList();

        }









        List<Payment> payments =

                paymentService.getAllPayments();



        if(payments == null){

            payments = Collections.emptyList();

        }









        long drivers = users.stream()

                .filter(user ->

                        user.getRole()!=null &&

                                user.getRole()

                                        .equalsIgnoreCase("DRIVER")

                )

                .count();









        long availableCars = cars.stream()

                .filter(car ->

                        Boolean.TRUE.equals(

                                car.getAvailability()

                        )

                )

                .count();









        long rentedCars = cars.stream()

                .filter(car ->

                        "RENTED"

                                .equalsIgnoreCase(

                                        car.getStatus()

                                )

                )

                .count();









        long pendingBookings = bookings.stream()

                .filter(booking ->

                        "PENDING"

                                .equalsIgnoreCase(

                                        booking.getStatus()

                                )

                )

                .count();









        long paidPayments = payments.stream()

                .filter(payment ->

                        "PAID"

                                .equalsIgnoreCase(

                                        payment.getStatus()

                                )

                )

                .count();









        model.addAttribute(

                "admin",

                admin

        );






        model.addAttribute(

                "users",

                users

        );






        model.addAttribute(

                "cars",

                cars

        );






        model.addAttribute(

                "bookings",

                bookings

        );






        model.addAttribute(

                "payments",

                payments

        );






        model.addAttribute(

                "drivers",

                drivers

        );






        model.addAttribute(

                "availableCars",

                availableCars

        );






        model.addAttribute(

                "rentedCars",

                rentedCars

        );






        model.addAttribute(

                "pendingBookings",

                pendingBookings

        );






        model.addAttribute(

                "paidPayments",

                paidPayments

        );









        return "admin";

    }



}