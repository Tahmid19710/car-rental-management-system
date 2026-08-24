package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.service.DriverService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.*;


import java.util.List;



@Controller
public class DriverController {



    private final DriverService driverService;





    public DriverController(

            DriverService driverService

    ){

        this.driverService = driverService;

    }









    // ==========================
    // Driver Dashboard
    // ==========================


    @GetMapping("/driver")
    public String driverDashboard(

            HttpSession session,

            Model model

    ){



        User driver = getDriver(session);





        if(driver == null){

            return "redirect:/login";

        }








        List<Car> cars =

                driverService.getAssignedCars(

                        driver.getUserId()

                );







        List<Booking> trips =

                driverService.getDriverTrips(

                        driver.getUserId()

                );








        model.addAttribute(

                "driver",

                driver

        );





        model.addAttribute(

                "cars",

                cars

        );





        model.addAttribute(

                "trips",

                trips

        );







        return "driver";


    }












    // ==========================
    // Driver Trips
    // ==========================


    @GetMapping("/driver/trips")
    public String driverTrips(

            HttpSession session,

            Model model

    ){



        User driver = getDriver(session);





        if(driver == null){

            return "redirect:/login";

        }







        model.addAttribute(

                "trips",

                driverService.getDriverTrips(

                        driver.getUserId()

                )

        );







        model.addAttribute(

                "driver",

                driver

        );







        return "driver-trips";


    }









    // ==========================
    // Status Update Page
    // ==========================


    @GetMapping("/driver/status")
    public String driverStatus(

            @RequestParam Long bookingId,

            HttpSession session,

            Model model

    ){



        User driver = getDriver(session);





        if(driver == null){

            return "redirect:/login";

        }








        model.addAttribute(

                "bookingId",

                bookingId

        );







        return "driver-status";


    }









    // ==========================
    // Update Trip Status
    // ==========================


    @PostMapping("/driver/status/update")
    public String updateStatus(

            @RequestParam Long bookingId,

            @RequestParam String status,

            HttpSession session

    ){



        User driver = getDriver(session);





        if(driver == null){

            return "redirect:/login";

        }







        driverService.updateTripStatus(

                bookingId,

                status

        );







        return "redirect:/driver/trips";


    }









    // ==========================
    // Driver Validation
    // ==========================


    private User getDriver(

            HttpSession session

    ){



        User driver =

                (User) session.getAttribute("loggedUser");







        if(driver == null){

            return null;

        }








        if(driver.getRole() == null ||

                !driver.getRole()
                        .equalsIgnoreCase("DRIVER")){


            return null;

        }








        return driver;


    }



}