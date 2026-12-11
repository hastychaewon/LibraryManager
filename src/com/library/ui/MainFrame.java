package com.library.ui;

//Importing the swing, the service and the model classes
import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {

    private Library library;
    private DefaultTableModel model;

    public MainFrame(Library library) {
        this.library = library;

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setTitle("Library Manager Demo");
        this.setLocationRelativeTo(null);

        String[] columnNames = {"ID", "Type", "Title", "Author", "Year", "Genre", "Status"};

        // DefaultTableModel lets you add/remove rows later
        model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);

        // JScrollPane shows the column headers and adds a scrollbar when rows overflow
        this.add(new JScrollPane(table));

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
