package com.library.model;

public abstract class LibraryItem {

    //Set the getters and setters
    //Superclass
    //Set some constraints for the setters
    //Figure out what to do for the abstract
    //Can just refractor later

    private String title;
    private int year;
    private final int id;

    public LibraryItem(String title, int year){
        this.id = id;
        this.title = title;
        this.year = year;
    }

    //Getters
    public int getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public int getYear(){
        return year;
    }

    //Setters
    public void setTitle(String title){
        if(title == NULL){
            System.out.println("Title cannot be empty.");
        }
        this.title = title;
    }

    public void setYear(int year){
        if(year < 1000){
            System.out.println("Year must not be below 1000"); //prolly will research about the book creation etc.
        }
        this.year = year;
    }


}
