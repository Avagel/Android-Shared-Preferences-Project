package com.example.myapplication;

import java.util.UUID;

public class TaskModel {

    String text;
    String id;
    boolean done = false;

    public TaskModel(String text){
        this.text = text;
        this.id = UUID.randomUUID().toString();
    }
    public String getID(){
        return id;
    }

    public String getText() {
        return text;
    }
    public boolean isDone() {
        return done;
    }
}
