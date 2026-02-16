package com.notehub.notsaver.dtos;

import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    @Nullable
    private Long userId;

    private String userName;

    private String password;
    private String email;
    private String phoneNumber;

}
