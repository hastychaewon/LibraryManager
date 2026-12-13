package com.library.model;

import java.time.Year;

public abstract class LibraryItem {

    //Set the getters and setters
    //Superclass
    //Set some constraints for the setters
    //Figure out what to do for the abstract
    //Can just refractor later

    private static int nextId = 1;

    private final int id;
    private String title;
    private int year;

    public LibraryItem(String title, int year) {
        this.id = nextId++;
        setTitle(title);
        setYear(year);
    }

    // Restores a saved ID and keeps nextId ahead so future items don't reuse it
    protected LibraryItem(int id, String title, int year) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive number.");
        }
        this.id = id;
        setTitle(title);
        setYear(year);
        if (id >= nextId) {
            nextId = id + 1;
        }
    }

    //Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    //Setters
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public void setYear(int year) {
        int currentYear = Year.now().getValue();
        if (year < 1450 || year > currentYear) {
            throw new IllegalArgumentException("Year must be between 1450 and " + currentYear + "."); // Never mind its 1450 on the requirements
        }
        this.year = year;
    }


    //Abstract Requirements
    public abstract String getDetails();

    //Encapsulation Requirements
    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}