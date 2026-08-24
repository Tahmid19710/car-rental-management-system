package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.BookingCar;
import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.repository.BookingCarRepository;
import com.tahmid.car_rental_system.repository.BookingRepository;
import com.tahmid.car_rental_system.repository.CarRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class BookingCarServiceImpl implements BookingCarService {



    private final BookingCarRepository bookingCarRepository;

    private final BookingRepository bookingRepository;

    private final CarRepository carRepository;





    public BookingCarServiceImpl(

            BookingCarRepository bookingCarRepository,

            BookingRepository bookingRepository,

            CarRepository carRepository

    ){

        this.bookingCarRepository = bookingCarRepository;

        this.bookingRepository = bookingRepository;

        this.carRepository = carRepository;

    }









    // =====================================
    // ADD CAR TO BOOKING
    // =====================================


    @Override
    public BookingCar addCarToBooking(

            BookingCar bookingCar,

            Long bookingId,

            Long carId

    ){



        Booking booking =

                bookingRepository.findById(bookingId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Booking not found"
                                )

                        );







        Car car =

                carRepository.findById(carId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Car not found"
                                )

                        );









        // ===============================
        // Check Car Availability
        // ===============================


        if(Boolean.FALSE.equals(car.getAvailability())){


            throw new RuntimeException(
                    "Car is not available"
            );


        }









        // ===============================
        // Set Booking
        // ===============================


        bookingCar.setBooking(booking);









        // ===============================
        // Set Car
        // ===============================


        bookingCar.setCar(car);









        // ===============================
        // Price
        // ===============================


        if(bookingCar.getPrice()==null){


            bookingCar.setPrice(
                    car.getPricePerDay()
            );


        }









        // ===============================
        // Auto Driver Assign
        // ===============================


        User driver = car.getDriver();




        if(driver != null){


            bookingCar.setDriver(driver);


            booking.setDriver(driver);


        }









        // ===============================
        // Status
        // ===============================


        if(bookingCar.getStatus()==null){


            bookingCar.setStatus(
                    "PENDING"
            );


        }









        // Save BookingCar


        BookingCar saved =

                bookingCarRepository.save(
                        bookingCar
                );









        // Update Booking List


        booking.getBookingCars()
                .add(saved);


        bookingRepository.save(
                booking
        );








        return saved;


    }









    // =====================================
    // GET ALL
    // =====================================


    @Override
    public List<BookingCar> getAllBookingCars(){


        return bookingCarRepository.findAll();


    }









    // =====================================
    // GET BY ID
    // =====================================


    @Override
    public BookingCar getBookingCarById(

            Long id

    ){



        return bookingCarRepository.findById(id)

                .orElseThrow(

                        () -> new RuntimeException(
                                "Booking Car not found"
                        )

                );


    }









    // =====================================
    // GET BY BOOKING
    // =====================================


    @Override
    public List<BookingCar> getCarsByBookingId(

            Long bookingId

    ){



        return bookingCarRepository

                .findByBookingBookingId(
                        bookingId
                );


    }









    // =====================================
    // GET BY CAR
    // =====================================


    @Override
    public List<BookingCar> getBookingCarsByCarId(

            Long carId

    ){



        return bookingCarRepository

                .findByCarCarId(
                        carId
                );


    }









    // =====================================
    // GET BY DRIVER
    // =====================================


    @Override
    public List<BookingCar> getBookingCarsByDriverId(

            Long driverId

    ){



        return bookingCarRepository

                .findByDriverUserId(
                        driverId
                );


    }









    // =====================================
    // DELETE
    // =====================================


    @Override
    public void deleteBookingCar(

            Long id

    ){


        bookingCarRepository.deleteById(id);


    }



}