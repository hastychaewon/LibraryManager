package com.library.model;

public class Book extends LibraryItem implements Borrowable{

    //Subclass
    //Set the getters and setters
    //Make use of the Interface
    //Identify the variables needed. research for some books basic identifiers
    //Set constraints like the superclass

    //Behavior
    //Borrow Rules, and formats book details

    public String author;
    public String genre;
    public boolean borrowed;
    private String whoBorrowed;

    public Book(String title, int year, String author, String genre){
        super(title, year);
        this.author = author;
        this.genre = genre;
        this.borrowed = false;
        this.whoBorrowed = NULL;
    }

    //Getters
    public String getAuthor(){
        return author;
    }

    public String getGenre(){
        return genre;
    }

    public String getWhoBorrowed(){
        return whoBorrowed;
    }

    //Setters
    public void setAuthor(String author) {
        if (author == NULL) {
            System.out.println("Title cannot be empty.");
        }
        this.author = author;
    }

    public void setGenre(String genre) {
        if (genre == NULL) {
            System.out.println("Title cannot be empty.");
        }
        this.genre = genre;
    }

    //implement the borrow behavior

    @Override
    public void borrow(String name) {
        if (borrowed) {
            System.out.println("Already borrowed by" + whoBorrowed() + ".").
        }
        if (name == NULL) {
            System.out.println("Borrower name cant be empty.").
        }
        this.borrowed = true;
        this.borrowerName = name;
    }

    @Override
    public void returnItem() {
        if (!borrowed) {
            System.out.println("Item is not borrowed.").
        }
        this.borrowed = false;
        this.borrowerName = null;
    }



}