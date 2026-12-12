package com.library;

//Importing the Classes
import com.library.model.Book;
import com.library.model.Magazine;
import com.library.service.Library;
import com.library.ui.MainFrame;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Sample data so the table isn't empty on first launch
        library.add(new Book("The Count of Monte Cristo", 1844, "Alexandre Dumas", "Fiction"));
        library.add(new Book("Animal Farm", 1945, "George Orwell", "Fiction"));
        library.add(new Book("East of Eden", 1952, "John Steinbeck", "Fiction"));
        library.add(new Book("Notes from Underground", 1864, "Fyodor Dostoevsky", "Psychological Fiction"));
        library.add(new Book("Crime and Punishment", 1866, "Fyodor Dostoevsky", "Psychological Fiction"));
        library.add(new Book("Horus Rising", 2006, "Dan Abnett", "Science Fiction"));
        library.add(new Book("The Hobbit", 1937, "J.R.R. Tolkien", "Fantasy"));
        library.add(new Book("The Lord of the Rings", 1954, "J.R.R. Tolkien", "Fantasy"));
        library.add(new Book("The Song of Achilles", 2011, "Madeline Miller", "Fantasy"));
        library.add(new Magazine("National Geographic", 2024, 3));

        // Start the GUI on the Swing event thread
        SwingUtilities.invokeLater(() -> new MainFrame(library).setVisible(true));
    }
}