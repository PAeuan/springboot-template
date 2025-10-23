package com.example.todoList.models.request;

public class NewTodoRequest {
    private String name;
    public NewTodoRequest(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
