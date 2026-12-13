package com.library.ui;

//Importing the swing, the service and the model classes
import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

// Main window: form at the top, search bar and table in the middle, buttons at the bottom
public class MainFrame extends JFrame {

    private Library library;
    private DefaultTableModel model;
    //Made the table a field so other methods can use it.
    private JTable table;

    private ItemFormPanel form = new ItemFormPanel();

    // The text box used for searching
    private JTextField searchField;

    // Builds the whole window
    public MainFrame(Library library) {
        this.library = library;

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(950, 600);
        this.setTitle("Library Manager");
        this.setLocationRelativeTo(null);   // center on screen

        String[] columnNames = {"ID", "Type", "Title", "Author", "Year", "Genre", "Status"};

        // Cells can't be edited directly, changes go through the form instead
        model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            //ID and Year are numbers, so they sort as numbers instead of text
            @Override
            public Class<?> getColumnClass(int column) {
                return (column == 0 || column == 4) ? Integer.class : String.class;
            }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);   // one row at a time
        table.setAutoCreateRowSorter(true);   // click a column header to sort by it

        // Clicking a row fills the form with that book or magazine
        table.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;   // ignore the in-between events while the click is still being processed
            LibraryItem item = selected();
            if (item instanceof Book) form.fillFrom((Book) item);
            else if (item instanceof Magazine) form.fillFrom((Magazine) item);
        });

        //Search Bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        searchField = new JTextField(22);
        searchField.addActionListener(e -> searchItems());   // pressing Enter also searches
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        addButton(searchPanel, "Search", this::searchItems);
        addButton(searchPanel, "Reset", this::resetSearch);

        //Search bar on the Table
        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.add(searchPanel, BorderLayout.NORTH);              // search bar above the table
        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);  // the scroll pane also shows the column headers


        // Action buttons along the bottom
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        addButton(buttons, "Add", () -> saveItem(false));
        addButton(buttons, "Edit", () -> saveItem(true));
        addButton(buttons, "Delete", this::deleteSelected);
        addButton(buttons, "Borrow", () -> borrowOrReturn(true));    // true = borrowing
        addButton(buttons, "Return", () -> borrowOrReturn(false));   // false = returning
        addButton(buttons, "Clear Form", () -> {
            table.clearSelection(); form.clear();   // deselect the row and empty the form
        });

        // BorderLayout: form at the top, table in the middle, buttons at the bottom
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));   // gap around the edges of the window
        content.add(form, BorderLayout.NORTH);
        content.add(tablePanel, BorderLayout.CENTER);   // tablePanel holds the search bar and the table
        content.add(buttons, BorderLayout.SOUTH);
        this.setContentPane(content);

        this.setJMenuBar(buildMenuBar());   // File menu at the top of the window

        refresh();   // load the items from the Library into the table
    }

    //Creates a button, connects it to an action, and adds it to a panel
    private void addButton(JPanel panel, String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        panel.add(button);
    }

    //Filters the table using Library.search()
    private void searchItems() {
        // refresh() reads the search box itself, so searching is just a refresh
        refresh();
    }

    //Clears the search input and reloads all items
    private void resetSearch() {
        searchField.setText("");
        refresh();
    }

    // Clears the table and reloads every item from the Library
    private void refresh() {
        // Refreshes the table with all items using the overloaded refresh
        // It uses whatever is typed in the search box, so the search stays after add/edit/delete
        refresh(library.search(searchField.getText()));
    }

    //Clears the table and loads a specific list of items used by refresh()
    private void refresh(ArrayList<LibraryItem> itemsToShow) {
        model.setRowCount(0);   // remove every row first
        for (int i = 0; i < itemsToShow.size(); i++) {
            LibraryItem item = itemsToShow.get(i);
            // Books and magazines fill the columns differently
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

    // Returns the item in the selected row or null if nothing is selected
    private LibraryItem selected() {
        int row = table.getSelectedRow();
        if (row == -1) return null;
        int modelRow = table.convertRowIndexToModel(row);   // sorting changes the row order, so convert the screen row to the model row
        int id = (Integer) model.getValueAt(modelRow, 0);   // the ID is in the first column
        return library.findById(id);
    }

    // Adds a new book or magazine, or updates the selected item when editing is true.
    private void saveItem(boolean editing) {
        LibraryItem item = selected();
        if (editing && item == null) {
            warn("Please select an item to edit.");
            return;
        }
        try {
            // When editing, the message uses the selected row's type, not the dropdown's
            String type = (editing ? item instanceof Magazine : form.isMagazine()) ? "Magazine" : "Book";   // remember before the form is cleared
            if (editing) {
                // Magazines and books have different fields, so each one gets its own update()
                if (item instanceof Magazine) {
                    library.update(item.getId(), form.getTitleInput(), form.getYearInput(), form.getIssueInput());
                } else if (item instanceof Book) {
                    library.update(item.getId(), form.getTitleInput(), form.getYearInput(), form.getAuthorInput(), form.getGenreInput());
                }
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

    // Borrows borrowing = true or returns borrowing = false the selected book
    private void borrowOrReturn(boolean borrowing) {
        LibraryItem item = selected();
        // Only items that implement Borrowable books can be borrowed, magazines can't
        if (!(item instanceof Borrowable)) {
            warn(item == null ? "Please select a book." : "Magazines are reference only.");
            return;
        }
        Borrowable b = (Borrowable) item;   // using the interface, so this works for any Borrowable item
        // Stop early if the book is already in the state the user is asking for
        if (b.isBorrowed() == borrowing) {
            warn(borrowing ? "This book is already borrowed." : "This book is not currently borrowed.");
            return;
        }
        if (!borrowing) {
            b.returnItem();
            refresh();
            info("Book returned.");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Borrower's name:");
        if (name == null) return;   // user pressed Cancel
        try {
            b.borrow(name);
            refresh();
            info("Book borrowed by " + name.trim() + ".");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            error(ex.getMessage());   // constraint for empty borrower name
        }
    }

    // Builds the File menu with Save, Load and Exit
    private JMenuBar buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem saveMenuItem = new JMenuItem("Save");
        JMenuItem loadMenuItem = new JMenuItem("Load");
        JMenuItem exitMenuItem = new JMenuItem("Exit");
        saveMenuItem.addActionListener(e -> saveLibrary());
        loadMenuItem.addActionListener(e -> loadLibrary());
        exitMenuItem.addActionListener(e -> System.exit(0));
        fileMenu.add(saveMenuItem);
        fileMenu.add(loadMenuItem);
        fileMenu.addSeparator();   // line between Load and Exit
        fileMenu.add(exitMenuItem);
        menuBar.add(fileMenu);
        return menuBar;
    }

    // Asks where to save, then writes the library to that file
    private void saveLibrary() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("library.txt"));   // suggested file name
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;   // user pressed Cancel
        File file = chooser.getSelectedFile();
        // Ask before replacing a file that already exists
        if (file.exists()) {
            int choice = JOptionPane.showConfirmDialog(this, file.getName() + " already exists. Overwrite it?",
                    "Confirm Save", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (choice != JOptionPane.YES_OPTION) return;
        }
        try {
            library.saveToFile(file);
            info("Library saved to " + file.getName() + ".");
        } catch (IOException ex) {
            fileError("Could not save the file: " + ex.getMessage());
        }
    }


    // Asks which file to open, then replaces the library's items with what's in it
    private void loadLibrary() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;   // user pressed Cancel
        File file = chooser.getSelectedFile();
        // Loading replaces everything and can't be undone, so ask first
        int choice = JOptionPane.showConfirmDialog(this, "Loading replaces everything currently in the library. Continue?",
                "Confirm Load", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice != JOptionPane.YES_OPTION) return;
        try {
            library.loadFromFile(file);
            searchField.setText("");   // clear the old search so every item shows
            refresh();
            form.clear();
            info("Loaded " + library.getAll().size() + " items from " + file.getName() + ".");
        } catch (IOException ex) {
            // A missing file or a bad line in the file ends up here, the library stays unchanged
            fileError("Could not load the file: " + ex.getMessage());
        }
    }

    // Popup helpers
    //Info popup for success messages
    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Library Manager", JOptionPane.INFORMATION_MESSAGE);
    }

    //Warning popup for things like "nothing is selected"
    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Notice", JOptionPane.WARNING_MESSAGE);
    }

    //Error popup
    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Invalid Input", JOptionPane.ERROR_MESSAGE);
    }

    //Error popup for save and load problems
    private void fileError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "File Error", JOptionPane.ERROR_MESSAGE);
    }
}