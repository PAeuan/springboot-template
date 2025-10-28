package com.example.todoList.service;

import com.example.todoList.entities.Todo;
import com.example.todoList.exceptions.TodoDueDateNotIncludedException;
import com.example.todoList.exceptions.TodoExceptionHandler;
import com.example.todoList.exceptions.TodoIDNotFoundException;
import com.example.todoList.exceptions.TodoNameNotIncludedException;
import com.example.todoList.models.request.NewTodoRequest;
import com.example.todoList.repositories.TodoRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service//business logic bean
public class TodoService {

    private final TodoRepository todoRepository;//dependency injection

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }//constructor injection of repo obj interface

    public List<Todo> getTodos() {
        return todoRepository.findAll();//injected object finds all existing objects?
    }

    public void addTodo(NewTodoRequest newTodoRequest) {//passes in obj creation request

        if(newTodoRequest.getName().isEmpty()){
            throw new TodoNameNotIncludedException("name cannot be null");
        }

        if(newTodoRequest.getDueDate() == null){
            throw new TodoDueDateNotIncludedException("due date cannot be null");
        }
            Todo todo = new Todo(newTodoRequest.getName(),false,newTodoRequest.getDueDate());//creates
            todoRepository.save(todo);

    }

    public void updateTodoCompleted(Long id){

        try
        {
            Optional<Todo> find = todoRepository.findById(id);

           Todo obj = find.get();

            obj.setCompleted(true);

            todoRepository.save(obj);
        }
        catch(Exception e)
        {
            throw new TodoIDNotFoundException("error",e);
        }

    }
}
