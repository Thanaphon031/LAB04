package com.example.lab03;

public abstract class Note {
    //Attibute
    protected String title;
    protected String createdDate;

    //getter method
    public String getTitle(){
        return title;
    }
    public String getCreatedDate(){
        return createdDate;
    }

    //setter method
    public void setTitle(String title){
        this.title = title;
    }
    public void setCreatedDate(String createdDate){
        this.createdDate = createdDate;
    }

    //Change signature
    //Method
    public abstract void display();

}