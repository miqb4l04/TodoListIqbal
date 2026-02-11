package com.muhammadiqbal.todolistapp.model;

public class Todo {
    public String title;
    public boolean isDone;

    public Todo(String title) {
        this.title = title;
        this.isDone = false;
    }
}
