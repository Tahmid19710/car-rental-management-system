package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.service.CarService;
import com.tahmid.car_rental_system.service.UserService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.*;



@Controller
public class CarViewController {



    private final CarService carService;

    private final UserService userService;





    public CarViewController(

            CarService carService,

            UserService userService

    ){

        this.carService = carService;

        this.userService = userService;

    }









    // ==========================
    // ADMIN SHOW ALL CARS
    // ==========================


    @GetMapping("/admin/cars")
    public String carsPage(

            @RequestParam(required=false) String keyword,

            @RequestParam(required=false) String status,

            HttpSession session,

            Model model

    ){


        if(!isAdmin(session)){

            return "redirect:/login";

        }



        if(keyword != null && !keyword.isEmpty()){


            model.addAttribute(
                    "cars",
                    carService.searchCars(keyword)
            );


        }
        else if(status != null && !status.isEmpty()){


            model.addAttribute(
                    "cars",
                    carService.getCarsByStatus(status)
            );


        }
        else{


            model.addAttribute(
                    "cars",
                    carService.getAllCars()
            );


        }





        model.addAttribute(
                "keyword",
                keyword
        );


        model.addAttribute(
                "status",
                status
        );



        return "cars";


    }









    // ==========================
    // ADD CAR PAGE
    // ==========================


    @GetMapping("/admin/cars/add")
    public String addCarPage(

            Model model,

            HttpSession session

    ){



        if(!isAdmin(session)){

            return "redirect:/login";

        }




        model.addAttribute(
                "car",
                new Car()
        );



        return "add-car";


    }









    // ==========================
    // SAVE CAR
    // ==========================


    @PostMapping("/admin/cars/save")
    public String saveCar(

            @ModelAttribute Car car,

            HttpSession session

    ){


        if(!isAdmin(session)){

            return "redirect:/login";

        }



        if(car.getAvailability()==null){

            car.setAvailability(true);

        }



        if(car.getStatus()==null){

            car.setStatus("AVAILABLE");

        }




        carService.saveCar(car);



        return "redirect:/admin/cars";


    }









    // ==========================
    // EDIT CAR
    // ==========================


    @GetMapping("/admin/cars/edit/{id}")
    public String editCar(

            @PathVariable Long id,

            Model model,

            HttpSession session

    ){



        if(!isAdmin(session)){

            return "redirect:/login";

        }




        model.addAttribute(

                "car",

                carService.getCarById(id)

        );



        return "add-car";


    }









    // ==========================
    // DELETE CAR
    // ==========================


    @GetMapping("/admin/cars/delete/{id}")
    public String deleteCar(

            @PathVariable Long id,

            HttpSession session

    ){


        if(!isAdmin(session)){

            return "redirect:/login";

        }




        carService.deleteCar(id);



        return "redirect:/admin/cars";


    }









    // ==========================
    // UPDATE CAR STATUS
    // ==========================


    @PostMapping("/admin/cars/update-status")
    public String updateCarStatus(

            @RequestParam Long carId,

            @RequestParam String status,

            HttpSession session

    ){



        if(!isAdmin(session)){

            return "redirect:/login";

        }




        carService.updateCarStatus(

                carId,

                status

        );





        return "redirect:/admin/cars";


    }









    // ==========================
    // ASSIGN DRIVER PAGE
    // ==========================


    @GetMapping("/admin/cars/assign/{id}")
    public String assignDriverPage(

            @PathVariable Long id,

            Model model,

            HttpSession session

    ){


        if(!isAdmin(session)){

            return "redirect:/login";

        }





        model.addAttribute(

                "car",

                carService.getCarById(id)

        );




        model.addAttribute(

                "drivers",

                userService.getUsersByRole("DRIVER")

        );





        return "assign-driver";


    }









    // ==========================
    // ASSIGN DRIVER
    // ==========================


    @PostMapping("/admin/cars/assign")
    public String assignDriver(

            @RequestParam Long carId,

            @RequestParam Long driverId,

            HttpSession session

    ){


        if(!isAdmin(session)){

            return "redirect:/login";

        }





        carService.assignDriver(

                carId,

                driverId

        );




        return "redirect:/admin/cars";


    }









    // ==========================
    // CUSTOMER AVAILABLE CARS
    // ==========================


    @GetMapping("/cars")
    public String customerCars(

            Model model

    ){



        model.addAttribute(

                "cars",

                carService.getAvailableCars()

        );





        return "customer-cars";


    }









    // ==========================
    // CUSTOMER CAR DETAILS
    // ==========================


    @GetMapping("/cars/{id}")
    public String carDetails(

            @PathVariable Long id,

            Model model

    ){



        model.addAttribute(

                "car",

                carService.getCarById(id)

        );





        return "car-details";


    }









    // ==========================
    // ADMIN CHECK
    // ==========================


    private boolean isAdmin(

            HttpSession session

    ){



        User admin =

                (User) session.getAttribute("loggedUser");





        return admin != null &&

                admin.getRole()!=null &&

                admin.getRole()

                        .equalsIgnoreCase("ADMIN");


    }



}