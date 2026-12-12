package com.library.service;

import com.library.model.Book;
import com.library.model.Magazine;
import com.library.model.LibraryItem;
import java.util.ArrayList;

public class Library {

    //ArrayList or the database
    //My Step 3 for this Project, integrating the add, edit, delete, and search
    //Should put constraints cause this is the sensitive part

    // Every book and magazine in the library is stored in this list
    private ArrayList<LibraryItem> items = new ArrayList<>();

    //Getters and Search

    // Returns a copy of the list so other classes can't change the real one directly
    public ArrayList<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    // Looks through the list for an item with this ID, returns null if there isn't one
    public LibraryItem findById(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                return items.get(i);
            }
        }
        return null;
    }

    // Returns the items whose title (or a book's author) contains the keyword, or everything if it's empty
    public ArrayList<LibraryItem> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAll();
        }
        ArrayList<LibraryItem> results = new ArrayList<>();
        // Normalize keyword and match title or author
        String target = keyword.trim().toLowerCase();
        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);
            boolean matchTitle = item.getTitle().toLowerCase().contains(target);
            boolean matchAuthor = false;

            // Only books have an author, so magazines can only match by title
            if (item instanceof Book) {
                matchAuthor = ((Book) item).getAuthor().toLowerCase().contains(target);
            }
            if (matchTitle || matchAuthor) {
                results.add(item);
            }
        }
        return results;
    }

    //Add, Remove and Update

    // Adds a book or magazine to the list, a null item is rejected
    public void add(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        items.add(item);
    }

    // Removes the item with this ID, returns true if it was found and removed
    public boolean remove(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    //A specifier or update method for both Book and Magazine

    // Updates a magazine's title, year and issue number (the setters check each value)
    public void update(int id, String title, int year, int issueNumber) {
        LibraryItem item = findById(id);
        if (!(item instanceof Magazine)) {
            throw new IllegalArgumentException("Selected item is not a Magazine.");
        }
        Magazine magazine = (Magazine) item;

        // Remember the old values so a failed edit doesn't leave the magazine half-changed
        String oldTitle = magazine.getTitle();
        int oldYear = magazine.getYear();
        int oldIssue = magazine.getIssueNumber();
        try {
            magazine.setTitle(title);
            magazine.setYear(year);
            magazine.setIssueNumber(issueNumber);
        } catch (IllegalArgumentException e) {
            // A setter rejected a value, so put the old values back and pass the error on
            magazine.setTitle(oldTitle);
            magazine.setYear(oldYear);
            magazine.setIssueNumber(oldIssue);
            throw e;
        }
    }

    // Updates a book's title, year, author and genre
    public void update(int id, String title, int year, String author, String genre) {
        LibraryItem item = findById(id);
        if (!(item instanceof Book)) {
            throw new IllegalArgumentException("Selected item is not a Book.");
        }
        Book book = (Book) item;

        // Same rollback as the magazine version: remember the old values first
        String oldTitle = book.getTitle();
        int oldYear = book.getYear();
        String oldAuthor = book.getAuthor();
        String oldGenre = book.getGenre();
        try {
            book.setTitle(title);
            book.setYear(year);
            book.setAuthor(author);
            book.setGenre(genre);
        } catch (IllegalArgumentException e) {
            // A setter rejected a value, so put the old values back and pass the error on
            book.setTitle(oldTitle);
            book.setYear(oldYear);
            book.setAuthor(oldAuthor);
            book.setGenre(oldGenre);
            throw e;
        }
    }
}