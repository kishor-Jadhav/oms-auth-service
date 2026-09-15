package com.hotel.auth_service.ExceptionHandling;

public class JWTTokenException extends RuntimeException{
     public JWTTokenException(String message){
          super(message);
     }
}
