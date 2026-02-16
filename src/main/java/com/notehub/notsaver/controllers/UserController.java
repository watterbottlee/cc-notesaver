package com.notehub.notsaver.controllers;

import com.notehub.notsaver.dtos.GlobalApiResponse;
import com.notehub.notsaver.dtos.UserDto;
import com.notehub.notsaver.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("createUser")
    public ResponseEntity<?> createUser(@RequestBody UserDto userDto){
        UserDto createduser = this.userService.createUser(userDto);
        if(createduser!=null){
            System.out.println("user created in database");
            GlobalApiResponse globalApiResponse = new GlobalApiResponse(
                    true,
                    "user created succesfully",
                    createduser,
                    HttpStatus.CREATED.toString()
            );
            System.out.println("global api response created with constructor");
            return new ResponseEntity<>(globalApiResponse, HttpStatus.CREATED);
        }else{
            GlobalApiResponse globalApiResponse = new GlobalApiResponse(
                    false,
                    "user cant be created ",
                    createduser,
                    HttpStatus.BAD_REQUEST.toString()
            );
           return new ResponseEntity<>(globalApiResponse,HttpStatus.BAD_REQUEST);
        }
    }
}
