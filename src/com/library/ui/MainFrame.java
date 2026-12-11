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
    //Made the table a field so other methods can use it.
    private JTable table;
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
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);   // one row at a time

        // Clicking a row fills the form with that book or magazine
        table.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            LibraryItem item = selected();
            if (item instanceof Book) form.fillFrom((Book) item);
            else if (item instanceof Magazine) form.fillFrom((Magazine) item);
        });

        // Action buttons along the bottom
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        addButton(buttons, "Add", () -> saveBook(false));
        addButton(buttons, "Edit", () -> saveBook(true));
        addButton(buttons, "Delete", this::deleteSelected);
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

    // Returns the item in the selected row (found by its ID), or null if nothing is selected
    private LibraryItem selected() {
        int row = table.getSelectedRow();
        if (row == -1) return null;
        int id = (Integer) model.getValueAt(row, 0);
        return library.findById(id);
    }

    // Adds a new book or magazine, or updates the selected book when editing is true
    private void saveBook(boolean editing) {
        LibraryItem item = selected();
        if (editing && !(item instanceof Book)) {
            warn("Please select a book to edit.");
            return;
        }
        try {
            String type = form.isMagazine() ? "Magazine" : "Book";   // remember before the form is cleared
            if (editing) {
                library.update(item.getId(), form.getTitleInput(), form.getYearInput(), form.getAuthorInput(), form.getGenreInput());
            } else if (form.isMagazine()) {
                library.add(new Magazine(form.getTitleInput(), form.getYearInput(), form.getIssueInput()));
            } else {
                library.add(new Book(form.getTitleInput(), form.getYearInput(), form.getAuthorInput(), form.getGenreInput()));
            }
            refresh();
            form.clear();
            info(type + (editing ? " updated." : " added."));
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());   // shows the setter's or parseNumber's message
        }
    }

    // Deletes the selected item after a Yes/No confirmation
    private void deleteSelected() {
        LibraryItem item = selected();
        if (item == null) {
            warn("Please select an item to delete.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete \"" + item.getTitle() + "\"?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            library.remove(item.getId());
            refresh();
            form.clear();
        }
    }

    // Popup helpers
    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Library Manager", JOptionPane.INFORMATION_MESSAGE);
    }

    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Notice", JOptionPane.WARNING_MESSAGE);
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Invalid Input", JOptionPane.ERROR_MESSAGE);
    }
}