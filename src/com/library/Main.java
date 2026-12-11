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
        library.add(new Book("Crime and Punishment", 1866, "Fyodor Dostoevsky", "Psychological Fiction"));
        library.add(new Magazine("National Geographic", 2024, 3));

        // Start the GUI on the Swing event thread
        SwingUtilities.invokeLater(() -> new MainFrame(library).setVisible(true));
    }
}