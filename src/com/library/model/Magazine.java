package com.library.model;

public class Magazine extends LibraryItem {

    //Subclass or alternative for the book.
    //Just like every file have add constraints
    //Trying to figure out whats the use for this.
    //Just differentiate it from the book and what does the magazine have that book doesnt have.


    //Behavior
    //it adds its Issue Number

    private int issueNumber;

    public Magazine(String title, int year, int issueNumber) {
        super(title, year);
        setIssueNumber(issueNumber);
    }

    public Magazine(int id, String title, int year, int issueNumber) {
        super(id, title, year);
        setIssueNumber(issueNumber);
    }

    //Getters
    public int getIssueNumber() {
        return issueNumber;
    }

    //Setters
    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be greater than 0.");
        }
        this.issueNumber = issueNumber;
    }

    //Abstract Requirements
    @Override
    public String getDetails() {
        return "ID: " + getId() + " | Magazine: " + getTitle() + " | Issue #" + issueNumber + " | Year: " + getYear() + " | Status: Reference Only";
    }

    //Encapsulation Requirements
    @Override
    public String toString() {
        return getTitle() + " - Issue #" + issueNumber + " (" + getYear() + ")";
    }
}