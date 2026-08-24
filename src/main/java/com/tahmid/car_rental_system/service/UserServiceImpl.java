package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.User;
import com.tahmid.car_rental_system.repository.UserRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class UserServiceImpl implements UserService {



    private final UserRepository userRepository;





    public UserServiceImpl(

            UserRepository userRepository

    ){

        this.userRepository = userRepository;

    }









    // ==========================
    // Save User
    // ==========================

    @Override
    public User saveUser(User user){


        return userRepository.save(user);


    }









    // ==========================
    // Get All Users
    // ==========================

    @Override
    public List<User> getAllUsers(){


        return userRepository.findAll();


    }









    // ==========================
    // Get User By ID
    // ==========================

    @Override
    public User getUserById(Long id){



        return userRepository.findById(id)

                .orElseThrow(

                        () -> new RuntimeException(
                                "User not found"
                        )

                );


    }









    // ==========================
    // Login
    // ==========================

    @Override
    public User login(

            String email,

            String password

    ){



        User user = userRepository.findByEmail(email)

                .orElseThrow(

                        () -> new RuntimeException(
                                "Email not found"
                        )

                );







        if(user.getPassword() == null){


            throw new RuntimeException(
                    "Password not set for this user"
            );


        }







        if(!user.getPassword().equals(password)){


            throw new RuntimeException(
                    "Wrong password"
            );


        }







        return user;


    }









    // ==========================
    // Delete User
    // ==========================

    @Override
    public void deleteUser(Long id){



        User user = userRepository.findById(id)

                .orElseThrow(

                        () -> new RuntimeException(
                                "User not found"
                        )

                );





        userRepository.delete(user);



    }









    // ==========================
    // Search User
    // ==========================

    @Override
    public List<User> searchUsers(

            String keyword

    ){



        return userRepository
                .findByNameContainingIgnoreCase(keyword);


    }









    // ==========================
    // Filter User By Role
    // ==========================

    @Override
    public List<User> getUsersByRole(

            String role

    ){



        return userRepository.findByRole(role);


    }









    // ==========================
    // Update Profile
    // ==========================

    @Override
    public User updateProfile(

            Long id,

            User updatedUser

    ){



        User user = userRepository.findById(id)

                .orElseThrow(

                        () -> new RuntimeException(
                                "User not found"
                        )

                );






        user.setName(

                updatedUser.getName()

        );





        user.setEmail(

                updatedUser.getEmail()

        );





        user.setPhone(

                updatedUser.getPhone()

        );







        return userRepository.save(user);


    }









    // ==========================
    // Change Password
    // ==========================

    @Override
    public void changePassword(

            Long id,

            String password

    ){



        User user = userRepository.findById(id)

                .orElseThrow(

                        () -> new RuntimeException(
                                "User not found"
                        )

                );







        user.setPassword(password);






        userRepository.save(user);



    }



}