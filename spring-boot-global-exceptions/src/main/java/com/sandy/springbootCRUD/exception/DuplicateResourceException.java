package com.sandy.springbootCRUD.exception;

public class DuplicateResourceException extends  RuntimeException{

    public  DuplicateResourceException(String msg){
         super(msg);
    }
}
