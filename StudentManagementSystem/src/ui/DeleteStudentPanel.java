
package sms.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DeleteStudentPanel extends JPanel {

    private JTextField idField;
    private DefaultTableModel model;

    public DeleteStudentPanel(DefaultTableModel model) {

        this.model = model;

        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel title = new JLabel("Delete Student");
        JLabel idLabel = new JLabel("Student ID:");

        idField = new JTextField();

        JButton deleteButton = new JButton("Delete Student");
        JButton clearButton = new JButton("Clear");

        add(title);
        add(new JLabel(""));

        add(idLabel);
        add(idField);

        add(deleteButton);
        add(clearButton);

        deleteButton.addActionListener(e -> deleteStudent());
        clearButton.addActionListener(e -> idField.setText(""));
    }

    private void deleteStudent() {

        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Enter Student ID!"
            );
            return;
        }

        for (int i = 0; i < model.getRowCount(); i++) {

            String existingId = model.getValueAt(i, 0).toString();

            if (existingId.equalsIgnoreCase(id)) {

                int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    model.removeRow(i);

                    JOptionPane.showMessageDialog(
                        this, "Student deleted successfully!"
                    );

                    idField.setText("");
                }

                return;
            }
        }

        JOptionPane.showMessageDialog(
            this, "Student not found!"
        );
    }
}
