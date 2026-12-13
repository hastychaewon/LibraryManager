package com.library.model;

public class Book extends LibraryItem implements Borrowable {

    //Subclass
    //Set the getters and setters
    //Make use of the Interface
    //Identify the variables needed. research for some books basic identifiers
    //Set constraints like the superclass

    //Behavior
    //Borrow Rules, and formats book details

    private String author;
    private String genre;
    private boolean borrowed;
    private String whoBorrowed;

    public Book(String title, int year, String author, String genre) {
        super(title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.whoBorrowed = null;
    }

    public Book(int id, String title, int year, String author, String genre) {
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.whoBorrowed = null;
    }

    //Getters
    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public String getWhoBorrowed() {
        return whoBorrowed;
    }

    //Setters
    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre cannot be empty.");
        }
        this.genre = genre.trim();
    }

    //implement the borrow behavior

    @Override
    public void borrow(String name) {
        if (borrowed) {
            throw new IllegalStateException("Already borrowed by " + whoBorrowed + ".");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        this.borrowed = true;
        this.whoBorrowed = name.trim();
    }

    @Override
    public void returnItem() {
        if (!borrowed) {
            throw new IllegalStateException("Item is not borrowed.");
        }
        this.borrowed = false;
        this.whoBorrowed = null;
    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }

    //Abstract Requirements
    @Override
    public String getDetails() {
        String status = borrowed ? "Borrowed by " + whoBorrowed : "Available";
        return "ID: " + getId() + " | Book: " + getTitle() + " | Author: " + author + " | Year: " + getYear() + " | Genre: " + genre + " | Status: " + status;
    }

    //Encapsulation Requirements
    @Override
    public String toString() {
        return getTitle() + " by " + author + " (" + getYear() + ")";
    }
}