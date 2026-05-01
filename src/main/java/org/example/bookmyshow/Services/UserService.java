package org.example.bookmyshow.Services;

import lombok.Setter;
import org.example.bookmyshow.Exceptions.PasswordMismatchException;
import org.example.bookmyshow.Exceptions.UserNotFoundException;
import org.example.bookmyshow.Models.User;
import org.example.bookmyshow.Respositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.net.PasswordAuthentication;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class UserService {

    public UserRepository userRepository;
   // private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public void login(String email,String password,String name)throws UserNotFoundException, PasswordMismatchException {
        Optional<User> userOptional = userRepository.findByEmail(email);
//        if(userOptional.isEmpty()){
//            System.out.println("Email doesn't exist please signUp");
//            User newUser = singUp(email,password,name);
//        }else{
            String hashedPassword = userOptional.get().getPassword();
            BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
            if(passwordEncoder.matches(password,hashedPassword)){
                System.out.println("Password Match, user can login");
            }else{
                throw new PasswordMismatchException("Wrong password");
            }
        //return userOptional;
    }

    User savedUser;
    public User singUp(String email, String password,String name)throws UserNotFoundException {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isPresent()){
            System.out.println("User is already present in the database");
        }else {
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            BCryptPasswordEncoder bcryptPasswordEncoder = new BCryptPasswordEncoder();
            user.setPassword(bcryptPasswordEncoder.encode(password));
            user.setBookings(new ArrayList<>());
            savedUser = userRepository.save(user);
        }
        return savedUser;

    }
}
