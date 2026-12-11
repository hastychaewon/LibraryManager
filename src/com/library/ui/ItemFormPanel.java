package com.library.ui;

//Added the models classes
import com.library.model.Book;
import com.library.model.Magazine;
import javax.swing.*;
import java.awt.*;

// The form for typing in a Book's or Magazine's info
public class ItemFormPanel extends JPanel {

    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{"Book", "Magazine"});
    private final JComboBox<String> genreBox = new JComboBox<>(new String[]{
            "Fiction", "Non-Fiction", "Psychological Fiction", "Mystery", "Science Fiction", "Fantasy",
            "Romance", "Horror", "Biography", "History", "Science", "Poetry"});
    private final JTextField titleField = new JTextField(20), authorField = new JTextField(20),
            yearField = new JTextField(6), issueField = new JTextField(6);

    // Lays out labels and inputs in a 6x2 grid (label left, input right)
    public ItemFormPanel() {
        super(new GridLayout(6, 2, 8, 6));
        setBorder(BorderFactory.createTitledBorder("Item Details"));

        String[] labels = {"Type:", "Title:", "Author:", "Year:", "Genre:", "Issue # (Magazine only):"};
        JComponent[] inputs = {typeBox, titleField, authorField, yearField, genreBox, issueField};
        for (int i = 0; i < labels.length; i++) {
            add(new JLabel(labels[i]));
            add(inputs[i]);
        }

        typeBox.addActionListener(e -> updateFields());   // switch fields when type changes
        updateFields();
    }

    // Books use author/genre, Magazines use issue number
    private void updateFields() {
        boolean magazine = isMagazine();
        authorField.setEnabled(!magazine);
        genreBox.setEnabled(!magazine);
        issueField.setEnabled(magazine);
    }

    public boolean isMagazine() {
        return "Magazine".equals(typeBox.getSelectedItem());
    }

    // Getters
    public String getTitleInput() {
        return titleField.getText().trim();
    }

    public String getAuthorInput() {
        return authorField.getText().trim();
    }

    public String getGenreInput() {
        return (String) genreBox.getSelectedItem();
    }

    public int getYearInput() {
        return parseNumber(yearField.getText(), "Year");
    }

    public int getIssueInput() {
        return parseNumber(issueField.getText(), "Issue number");
    }

    // Turns text into a number, with a clear error if it's empty or not a number
    private int parseNumber(String text, String fieldName) {
        text = text.trim();
        if (text.isEmpty()) throw new IllegalArgumentException(fieldName + " cannot be empty.");
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " must be a whole number.");
        }
    }

    // Fills the form with a book's info when its row is clicked
    public void fillFrom(Book book) {
        typeBox.setSelectedItem("Book");
        titleField.setText(book.getTitle());
        authorField.setText(book.getAuthor());
        yearField.setText(String.valueOf(book.getYear()));
        issueField.setText("");
        // Select the genre, adding it to the list first if it's missing
        for (int i = 0; i < genreBox.getItemCount(); i++) {
            if (genreBox.getItemAt(i).equalsIgnoreCase(book.getGenre())) {
                genreBox.setSelectedIndex(i);
                return;
            }
        }
        genreBox.addItem(book.getGenre());
        genreBox.setSelectedItem(book.getGenre());
    }

    // Fills the form with a magazine's info when its row is clicked
    public void fillFrom(Magazine mag) {
        typeBox.setSelectedItem("Magazine");
        titleField.setText(mag.getTitle());
        authorField.setText("");
        yearField.setText(String.valueOf(mag.getYear()));
        issueField.setText(String.valueOf(mag.getIssueNumber()));
    }

    // Resets every field and puts the cursor back in the title box
    public void clear() {
        typeBox.setSelectedIndex(0);
        genreBox.setSelectedIndex(0);
        for (JTextField f : new JTextField[]{titleField, authorField, yearField, issueField}) {
            f.setText("");
        }
        titleField.requestFocusInWindow();
    }

}