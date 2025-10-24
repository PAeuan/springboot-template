package com.example.todoList.exceptions;

public class TodoIDNotFoundException extends RuntimeException {

    public TodoIDNotFoundException(String m){
        super(m);
    }
}
