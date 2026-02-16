package com.notehub.notsaver.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GlobalApiResponse<T>{
    private boolean success;
    private String message;
    private T data;
    private String HttpStatus;

    //ye bas checkup h. nhi v likho ge toh chalega
    public String toString(){
        return "success: "+success+ "message :"+message+ " data :"+data+ " HttpStatus: "+HttpStatus;
    }
}
