package com.example.todoList.service;

import com.example.todoList.entities.Todo;
import com.example.todoList.exceptions.TodoIDNotFoundException;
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
        Todo todo = new Todo(newTodoRequest.getName(),false,newTodoRequest.getDueDate());//creates
        todoRepository.save(todo);

    }

    public void updateTodoCompleted(Long id){

        Optional<Todo> find = todoRepository.findById(id);

        if(find.isPresent()){
            Todo obj = find.get();

            obj.setCompleted(true);

            todoRepository.save(obj);
        }
        else{
            throw new TodoIDNotFoundException("id given is not considered valid");
        }
    }
}
