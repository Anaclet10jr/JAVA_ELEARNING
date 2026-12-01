
package sms.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UpdateStudentPanel extends JPanel {

    private JTextField idField;
    private JTextField nameField;
    private JComboBox<String> courseBox;

    private DefaultTableModel model;
    private int selectedRow = -1;

    public UpdateStudentPanel(DefaultTableModel model) {

        this.model = model;

        setLayout(new GridLayout(6, 2, 10, 10));

        JLabel title = new JLabel("Update Student Details");
        JLabel idLabel = new JLabel("Student ID:");
        JLabel nameLabel = new JLabel("Student Name:");
        JLabel courseLabel = new JLabel("Course:");

        idField = new JTextField();
        nameField = new JTextField();

        String[] courses = {
            "Information Technology",
            "Networking",
            "Software Development"
        };

        courseBox = new JComboBox<>(courses);

        JButton findButton = new JButton("Find Student");
        JButton updateButton = new JButton("Update Student");
        JButton clearButton = new JButton("Clear");

        add(title);
        add(new JLabel(""));

        add(idLabel);
        add(idField);

        add(nameLabel);
        add(nameField);

        add(courseLabel);
        add(courseBox);

        add(findButton);
        add(updateButton);

        add(clearButton);
        add(new JLabel(""));

        findButton.addActionListener(e -> findStudent());
        updateButton.addActionListener(e -> updateStudent());
        clearButton.addActionListener(e -> clearFields());
    }

    private void findStudent() {

        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Student ID!");
            return;
        }

        selectedRow = -1;

        for (int i = 0; i < model.getRowCount(); i++) {

            String existingId = model.getValueAt(i, 0).toString();

            if (existingId.equalsIgnoreCase(id)) {

                selectedRow = i;

                nameField.setText(
                    model.getValueAt(i, 1).toString()
                );

                courseBox.setSelectedItem(
                    model.getValueAt(i, 2).toString()
                );

                JOptionPane.showMessageDialog(
                    this, "Student found!"
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Student not found!");
    }

    private void updateStudent() {

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                this, "Find a student first!"
            );
            return;
        }

        String name = nameField.getText().trim();
        String course = (String) courseBox.getSelectedItem();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Student name cannot be empty!"
            );
            return;
        }

        model.setValueAt(name, selectedRow, 1);
        model.setValueAt(course, selectedRow, 2);

        JOptionPane.showMessageDialog(
            this, "Student updated successfully!"
        );

        clearFields();
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        courseBox.setSelectedIndex(0);
        selectedRow = -1;
    }
}
