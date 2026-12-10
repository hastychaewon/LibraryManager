package com.library.ui;

//Importing the swing and the service
import com.library.service.Library;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame{

    private Library library;
    private DefaultTableModel model;

  public MainFrame(Library library){
        this.library = library;

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800,600);
        this.setTitle("Library Manager Demo");
        this.setLocationRelativeTo(null);

        String [] columnNames = {"ID", "Type", "Title", "Author", "Year", "Genre", "Status"};

        // DefaultTableModel lets you add/remove rows later
        model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);

        this.add(new JScrollPane(table));

        this.setVisible(true);

    }




}


