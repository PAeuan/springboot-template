package com.example.todoList.models.request;

import java.time.LocalDate;

public class NewTodoRequest {
    private String name;
    private boolean completed;
    private LocalDate dueDate;

    public NewTodoRequest(String name, boolean completed, LocalDate dueDate) {
        this.name = name;
        this.completed = completed;
        this.dueDate = dueDate;

    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public boolean getCompleted() {
        return completed;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
