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

        // DefaultTableModel lets you add/remove rows later
        model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);

        // Action buttons along the bottom (not working yet)
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        for (String text : new String[]{"Add", "Edit", "Delete", "Borrow", "Return", "Clear Form"}) {
            buttons.add(new JButton(text));
        }

        // BorderLayout: form at the top, table in the middle, buttons at the bottom
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        content.add(form, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        this.setContentPane(content);

        refresh();   // load the items from the Library into the table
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
}