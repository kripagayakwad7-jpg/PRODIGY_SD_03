package com.kripa.contactmanager;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ContactManager extends JFrame {

    JTextField nameField = new JTextField();
    JTextField phoneField = new JTextField();
    JTextField emailField = new JTextField();

    JButton addButton = new JButton("Add");
    JButton deleteButton = new JButton("Delete");

    DefaultListModel<String> listModel = new DefaultListModel<>();
    JList<String> contactList = new JList<>(listModel);

    ArrayList<Contact> contacts = new ArrayList<>();

    public ContactManager() {

        setTitle("Contact Manager");
        setSize(400,300);
        setLayout(new GridLayout(6,2,5,10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Name:"));
        add(nameField);

        add(new JLabel("Phone:"));
        add(phoneField);

        add(new JLabel("Email:"));
        add(emailField);

        add(addButton);
        add(deleteButton);

        add(new JScrollPane(contactList));
        add(new JLabel(""));

        addButton.addActionListener(e -> {

            String name = nameField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            Contact c = new Contact(name, phone, email);

            contacts.add(c);
            listModel.addElement(c.toString());

            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");
        });

        deleteButton.addActionListener(e -> {

            int index = contactList.getSelectedIndex();

            if(index != -1){
                contacts.remove(index);
                listModel.remove(index);
            }

        });

        setVisible(true);
    }

    public static void main(String[] args) {

        new ContactManager();

    }
}