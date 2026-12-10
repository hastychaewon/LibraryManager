package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;
import java.util.ArrayList;

public class Library {

    //ArrayList or the database
    //My Step 3 for this Project, integrating the add, edit, delete, and search
    //Should put constraints cause this is the sensitive part

    private ArrayList<LibraryItem> items = new ArrayList<>();

    //Getters and Search

    public ArrayList<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public LibraryItem findById(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                return items.get(i);
            }
        }
        return null;
    }

    public ArrayList<LibraryItem> search(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAll();
        }
        // Normalize keyword and match title or author
        String target = keyword.trim().toLowerCase();
        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);
            boolean matchTitle = item.getTitle().toLowerCase().contains(target);
            boolean matchAuthor = false;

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
    public void add(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        items.add(item);
    }

    public boolean remove(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public void update(int id, String title, int year, String author, String genre) {
        LibraryItem item = findById(id);
        if (!(item instanceof Book)) {
            throw new IllegalArgumentException("Only Book items can be updated.");
        }
        Book book = (Book) item;
        book.setTitle(title);
        book.setYear(year);
        book.setAuthor(author);
        book.setGenre(genre);
    }
}