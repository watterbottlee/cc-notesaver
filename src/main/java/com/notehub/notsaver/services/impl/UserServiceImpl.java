package com.notehub.notsaver.services.impl;

import com.notehub.notsaver.dtos.UserDto;
import com.notehub.notsaver.entities.User;
import com.notehub.notsaver.repos.UserRepo;
import com.notehub.notsaver.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = this.DtoToUser(userDto);
        try{
            User createdUser = this.userRepo.save(user);
            return this.userToDto(createdUser);
        }catch(Exception e){
            System.out.println("user cant be created");
            return null;
        }
    }

    public UserDto userToDto(User user){
        UserDto userDto = new UserDto();
        userDto.setUserName(user.getUserName());
        userDto.setUserId(user.getUserId());
        userDto.setEmail(user.getEmail());
        userDto.setPassword(user.getPassword());
        userDto.setPhoneNumber(user.getPhoneNumber());

        return userDto;
    }
    public User DtoToUser(UserDto userDto){
        User user = new User();
        user.setUserName(userDto.getUserName());
        user.setUserId(userDto.getUserId());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setPhoneNumber(userDto.getPhoneNumber());
        return user;
    }
}
