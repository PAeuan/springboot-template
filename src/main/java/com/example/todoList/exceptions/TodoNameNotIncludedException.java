package com.example.todoList.exceptions;

public class TodoNameNotIncludedException extends RuntimeException
{

    public TodoNameNotIncludedException(String e)
    {
        super(e);
    }

}
