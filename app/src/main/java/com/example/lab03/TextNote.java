package com.example.lab03;

public class TextNote extends Note {
    //Attribute
    private String textContent;

    //getter method
    public String getTextContent(){
        return textContent;
    }

    //setter method
    public void setTextContent(String inputText){
        this.textContent = inputText;
    }

    //method
    @Override
    public void display() {
        System.out.println(getTitle() + ": " + textContent + " (" + getCreatedDate() + ")");
    }
}