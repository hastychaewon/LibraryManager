package com.library.ui;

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
}