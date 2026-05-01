package org.example.bookmyshow;

import org.example.bookmyshow.Controller.UserController;
import org.example.bookmyshow.DTO.SignUpRequestDto;
import org.example.bookmyshow.Exceptions.PasswordMismatchException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class BookMyShowApplication implements CommandLineRunner {
    //Base base = new Base();
    @Autowired
    public UserController userController;

    public static void main(String[] args) {
        SpringApplication.run(BookMyShowApplication.class, args);
        System.out.println("BookMyShowApplication started");

    }

    public void run(String... args) throws Exception {

        SignUpRequestDto signUpRequestDto = new SignUpRequestDto();
        signUpRequestDto.setEmail("LionelMessi@gmail.com");
        signUpRequestDto.setPassword("password");
        signUpRequestDto.setName("Lionel Messi");
        try {
            userController.login(signUpRequestDto);
        }
        catch (Exception e){
            throw new PasswordMismatchException("Wrong password");
            //System.out.println("Login failed");
        }
        userController.signUp(signUpRequestDto);



       /// user

//        SignUpRequestDto signUpRequestDto2 = new SignUpRequestDto();
//        signUpRequestDto2.setEmail("preetyBhondu@gmail.com");
//        signUpRequestDto2.setPassword("password");
//        signUpRequestDto2.setName("preetyBhondu");
//        userController.signUp(signUpRequestDto2);

    }
}
