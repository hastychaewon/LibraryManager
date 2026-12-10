package com.library;

//Importing the Classes
import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.service.Library;
import java.util.ArrayList;

//Testing The Project with Hardcoded Data
public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book crimeAndPunishment = new Book("Crime and Punishment", 1866, "Fyodor Dostoevsky", "Psychological Fiction");
        library.add(crimeAndPunishment);

        ArrayList<LibraryItem> items = library.getAll();
        for (int i = 0; i < items.size(); i++) {
            System.out.println(items.get(i).getDetails());
        }
    }
}