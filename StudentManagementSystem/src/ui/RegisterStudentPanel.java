
package sms.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import sms.database.StudentDAO;

public class RegisterStudentPanel extends JPanel {

    private JTextField nameField;
    private JTextField idField;
    private JComboBox<String> courseBox;

    private DefaultTableModel model;
    private StudentDAO dao;

    public RegisterStudentPanel(
        DefaultTableModel model,
        StudentDAO dao
    ) {

        this.model = model;
        this.dao = dao;

        setLayout(new GridLayout(6, 2, 10, 10));
        setBackground(Color.WHITE);

        JLabel nameLabel = new JLabel("Student Name:");
        JLabel idLabel = new JLabel("Student ID:");
        JLabel courseLabel = new JLabel("Course:");

        nameField = new JTextField();
        idField = new JTextField();

        String[] courses = {
            "Information Technology",
            "Networking",
            "Software Development"
        };

        courseBox = new JComboBox<>(courses);

        JButton saveButton = new JButton("Save Student");
        JButton clearButton = new JButton("Clear");

        add(idLabel);
        add(idField);

        add(nameLabel);
        add(nameField);

        add(courseLabel);
        add(courseBox);

        add(saveButton);
        add(clearButton);

        saveButton.addActionListener(e -> saveStudent());
        clearButton.addActionListener(e -> clearFields());
    }

    private void saveStudent() {

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String course = (String) courseBox.getSelectedItem();

        if (id.isEmpty() || name.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill in all fields!"
            );

            return;
        }

        // Save student in MySQL
        boolean saved = dao.addStudent(id, name, course);

        if (saved) {

            // Update the displayed table
            model.addRow(new Object[]{id, name, course});

            JOptionPane.showMessageDialog(
                this, "Student saved successfully in MySQL!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Student could not be saved. Check the ID or database connection."
            );
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        courseBox.setSelectedIndex(0);
    }
}
