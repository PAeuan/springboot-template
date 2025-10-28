package com.example.todoList.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TodoExceptionHandler {

    @ExceptionHandler(TodoIDNotFoundException.class)
    public ResponseEntity<String> handleTodoIdNotFound(TodoIDNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }


    @ExceptionHandler(TodoNameNotIncludedException.class)
    public ResponseEntity<String> handleNameNotIncluded(TodoNameNotIncludedException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @ExceptionHandler(TodoDueDateNotIncludedException.class)
    public ResponseEntity<String> handleDueDateNotIncluded(TodoDueDateNotIncludedException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
}
