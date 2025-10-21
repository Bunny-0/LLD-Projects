package com.example.LLD.controller;


import com.example.LLD.DTO.UserRequestDto;
import com.example.LLD.DTO.userResponseDto;
import com.example.LLD.Service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/user")
public class userController {

    UserServiceImpl userService;

    @Autowired
    public userController(UserServiceImpl userService){
        this.userService = userService;
    }


    @PostMapping("/createUser")
    public userResponseDto createUser(UserRequestDto userRequestDto){
        userResponseDto res=userService.createUser(userRequestDto);
        return res;
    }
}
