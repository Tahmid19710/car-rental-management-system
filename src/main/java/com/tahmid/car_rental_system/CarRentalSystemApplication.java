package com.tahmid.car_rental_system;


import com.tahmid.car_rental_system.entity.User;
import com.tahmid.car_rental_system.repository.UserRepository;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;



@SpringBootApplication
public class CarRentalSystemApplication {



	public static void main(String[] args) {


		SpringApplication.run(
				CarRentalSystemApplication.class,
				args
		);


	}





	@Bean
	CommandLineRunner createAdmin(UserRepository userRepository){


		return args -> {


			if(userRepository.findByEmail("admin@gmail.com").isEmpty()){



				User admin = new User();


				admin.setName("Admin");


				admin.setEmail("admin@gmail.com");


				admin.setPassword("123456");


				admin.setRole("ADMIN");


				admin.setPhone("01700000000");


				admin.setAddress("Dhaka");



				userRepository.save(admin);



				System.out.println(
						"========== ADMIN CREATED =========="
				);


			}
			else{


				System.out.println(
						"========== ADMIN ALREADY EXISTS =========="
				);


			}


		};


	}


}