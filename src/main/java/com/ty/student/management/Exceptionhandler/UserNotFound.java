package com.ty.student.management.Exceptionhandler;

public class UserNotFound extends RuntimeException{
   public UserNotFound(String message) {
     super(message);
   }
}
