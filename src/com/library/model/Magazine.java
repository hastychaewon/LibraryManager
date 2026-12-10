package com.library.model;

public class Magazine extends LibraryItem implements Borrowable{

    //Subclass or alternative for the book.
    //Just like every file have add constraints
    //Trying to figure out whats the use for this.
    //Just differentiate it from the book and what does the magazine have that book doesnt have.


    //Behavior
    //it adds its Issue Number

    private int issueNumber;

    public Magazine(String title, int year, int issueNumber) {
        super(title, year);
        this.issueNumber = issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) {
            System.out.println("Issue number must be greater than 0.");
        }
        this.issueNumber = issueNumber;
    }


}