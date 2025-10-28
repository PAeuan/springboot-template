package com.example.todoList.exceptions;


public class TodoIDNotFoundException extends RuntimeException
{

    public TodoIDNotFoundException(String e, Throwable error)
    {
        super(e,error);
    }
}
