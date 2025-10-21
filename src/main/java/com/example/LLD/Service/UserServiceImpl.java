package com.example.LLD.Service;


import com.example.LLD.DTO.UserRequestDto;
import com.example.LLD.DTO.userResponseDto;
import com.example.LLD.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl {

    UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public userResponseDto createUser(UserRequestDto userRequestDto){
        //logic to save user

        return null;
    }
}
