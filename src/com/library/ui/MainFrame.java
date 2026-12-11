package com.library.ui;

//Importing the swing, the service and the model classes
import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {

    private Library library;
    private DefaultTableModel model;
    private ItemFormPanel form = new ItemFormPanel();

    public MainFrame(Library library) {
        this.library = library;

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(950, 600);
        this.setTitle("Library Manager Demo");
        this.setLocationRelativeTo(null);   // center on screen

        String[] columnNames = {"ID", "Type", "Title", "Author", "Year", "Genre", "Status"};

        // Cells can't be edited directly; changes go through the form instead
        model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);

        // Action buttons along the bottom
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        addButton(buttons, "Add", this::saveBook);
        buttons.add(new JButton("Edit"));     // not working yet
        buttons.add(new JButton("Delete"));   // not working yet
        buttons.add(new JButton("Borrow"));   // not working yet
        buttons.add(new JButton("Return"));   // not working yet
        addButton(buttons, "Clear Form", () -> {
            table.clearSelection(); form.clear();
        });

        // BorderLayout: form at the top, table in the middle, buttons at the bottom
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        content.add(form, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        this.setContentPane(content);

        refresh();   // load the items from the Library into the table
    }

    // Creates a button, connects it to an action, and adds it to a panel
    private void addButton(JPanel panel, String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        panel.add(button);
    }

    // Clears the table and reloads every item from the Library
    private void refresh() {
        model.setRowCount(0);
        for (LibraryItem item : library.getAll()) {
            if (item instanceof Book) {
                Book b = (Book) item;
                model.addRow(new Object[]{b.getId(), "Book", b.getTitle(), b.getAuthor(), b.getYear(), b.getGenre(),
                        b.isBorrowed() ? "Borrowed (" + b.getWhoBorrowed() + ")" : "Available"});
            } else if (item instanceof Magazine) {
                Magazine m = (Magazine) item;
                model.addRow(new Object[]{m.getId(), "Magazine", m.getTitle(), "-", m.getYear(),
                        "Issue #" + m.getIssueNumber(), "Reference Only"});
            }
        }
    }

    // Adds the book or the magazine to the column/form
    private void saveBook() {
        try {
            String type = form.isMagazine() ? "Magazine" : "Book";   // remember before the form is cleared
            if (form.isMagazine()) {
                library.add(new Magazine(form.getTitleInput(), form.getYearInput(), form.getIssueInput()));
            } else {
                library.add(new Book(form.getTitleInput(), form.getYearInput(), form.getAuthorInput(), form.getGenreInput()));
            }
            refresh();
            form.clear();
            info(type + " added.");
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());   // shows the setter's or parseNumber's message
        }
    }

    // Popup helpers
    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Library Manager", JOptionPane.INFORMATION_MESSAGE);
    }
    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Invalid Input", JOptionPane.ERROR_MESSAGE);
    }
}