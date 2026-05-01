package org.example.bookmyshow.Controller;

import org.example.bookmyshow.DTO.ResponseStatus;
import org.example.bookmyshow.DTO.SignUpRequestDto;
import org.example.bookmyshow.DTO.SignUpResponseDto;
import org.example.bookmyshow.Models.User;
import org.example.bookmyshow.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.Optional;


@Controller
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    SignUpResponseDto response = new SignUpResponseDto();
    public SignUpResponseDto signUp(SignUpRequestDto request) {
        User user;
        //return null;
        try {
            user = userService.singUp(request.getEmail(), request.getPassword()
                                        , request.getName());
            response.setResponseStatus(ResponseStatus.Success);
            response.setUserId(user.getId());
        }catch (Exception e){
            response.setResponseStatus(ResponseStatus.Failure);
        }
        return response;
    }

    public SignUpResponseDto login(SignUpRequestDto request) {
        //
        //return null;
        try {
            userService.login(request.getEmail(), request.getPassword()
                    , request.getName());
            response.setResponseStatus(ResponseStatus.Success);
           // response.setUserId(userOptional.get().getId());
        }catch (Exception e){
            throw new RuntimeException("Password Incorrect.");
            //response.setResponseStatus(ResponseStatus.Failure);
        }
        return response;
    }
}
