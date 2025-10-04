package com.sanh.ecommerce.exception;

public class UserException extends BaseException{
    public UserException(String message){
        super("user."+message);
    }
    public static UserException userNotFound(String id){
        return new UserException("not.found");
    }
    public static UserException userAlreadyExists(String id){
        return new UserException("already.exists");
    }
   public static UserException emailAlreadyExists(String id){
        return new UserException("email.already.exists");
    }
    public static UserException passwordNotMatch(String id){
        return new UserException("password.not.match");
    }
    public static UserException tokenExpired(String id){
        return new UserException("token.expired");
    }


}
