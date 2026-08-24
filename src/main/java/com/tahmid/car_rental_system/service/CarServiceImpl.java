package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.repository.CarRepository;
import com.tahmid.car_rental_system.repository.UserRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class CarServiceImpl implements CarService {



    private final CarRepository carRepository;

    private final UserRepository userRepository;





    public CarServiceImpl(

            CarRepository carRepository,

            UserRepository userRepository

    ){

        this.carRepository = carRepository;

        this.userRepository = userRepository;

    }









    // =====================================
    // SAVE CAR
    // =====================================


    @Override
    public Car saveCar(Car car){



        if(car.getAvailability()==null){

            car.setAvailability(true);

        }



        if(car.getStatus()==null){

            car.setStatus("AVAILABLE");

        }





        return carRepository.save(car);


    }









    // =====================================
    // SAVE CAR WITH OWNER
    // =====================================


    @Override
    public Car saveCarWithOwner(

            Car car,

            Long ownerId

    ){



        User owner =

                userRepository.findById(ownerId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Owner not found"
                                )

                        );





        car.setOwner(owner);





        if(car.getAvailability()==null){

            car.setAvailability(true);

        }



        if(car.getStatus()==null){

            car.setStatus("AVAILABLE");

        }






        return carRepository.save(car);


    }









    // =====================================
    // ASSIGN DRIVER
    // =====================================


    @Override
    public Car assignDriver(

            Long carId,

            Long driverId

    ){



        Car car =

                carRepository.findById(carId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Car not found"
                                )

                        );







        User driver =

                userRepository.findById(driverId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Driver not found"
                                )

                        );





        car.setDriver(driver);





        return carRepository.save(car);


    }









    // =====================================
    // GET ALL
    // =====================================


    @Override
    public List<Car> getAllCars(){


        return carRepository.findAll();


    }









    // =====================================
    // GET BY ID
    // =====================================


    @Override
    public Car getCarById(Long id){



        return carRepository.findById(id)

                .orElseThrow(

                        () -> new RuntimeException(
                                "Car not found"
                        )

                );


    }









    // =====================================
    // DELETE
    // =====================================


    @Override
    public void deleteCar(Long id){



        Car car =

                getCarById(id);



        carRepository.delete(car);


    }









    // =====================================
    // UPDATE STATUS
    // =====================================


    @Override
    public Car updateCarStatus(

            Long carId,

            String status

    ){



        Car car =

                getCarById(carId);





        car.setStatus(status);






        if(status.equalsIgnoreCase("RENTED")){


            car.setAvailability(false);


        }

        else if(status.equalsIgnoreCase("AVAILABLE")){


            car.setAvailability(true);


        }






        return carRepository.save(car);


    }









    // =====================================
    // SEARCH
    // =====================================


    @Override
    public List<Car> searchCars(

            String keyword

    ){



        return carRepository

                .findByNameContainingIgnoreCase(keyword);


    }









    // =====================================
    // FILTER STATUS
    // =====================================


    @Override
    public List<Car> getCarsByStatus(

            String status

    ){



        return carRepository.findByStatus(status);


    }









    // =====================================
    // AVAILABLE CARS
    // =====================================


    @Override
    public List<Car> getAvailableCars(){



        return carRepository

                .findByAvailabilityTrue();


    }



}