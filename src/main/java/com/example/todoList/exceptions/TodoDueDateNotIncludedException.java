package com.example.todoList.exceptions;

public class TodoDueDateNotIncludedException extends RuntimeException
{

    public TodoDueDateNotIncludedException(String e)
    {
        super(e);
    }

}
