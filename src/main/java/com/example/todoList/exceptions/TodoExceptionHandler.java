package com.example.todoList.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TodoExceptionHandler {

    @ExceptionHandler(TodoIDNotFoundException.class)
    public String handleTodoIdNotFound(TodoIDNotFoundException ex) {
        return "need to add a valid ID";
    }
}
