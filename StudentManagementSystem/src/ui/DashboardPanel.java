
package sms.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private DefaultTableModel model;
    private JLabel countLabel;

    public DashboardPanel(DefaultTableModel model) {

        this.model = model;

        setLayout(new GridLayout(3, 1, 10, 10));
        setBackground(Color.WHITE);

        JLabel title = new JLabel(
            "STUDENT MANAGEMENT DASHBOARD",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel description = new JLabel(
            "Welcome to Student Management System",
            SwingConstants.CENTER
        );

        countLabel = new JLabel("", SwingConstants.CENTER);
        countLabel.setFont(new Font("Arial", Font.BOLD, 22));

        add(title);
        add(description);
        add(countLabel);

        refreshCount();
    }

    public void refreshCount() {

        int total = model.getRowCount();

        countLabel.setText(
            "Total Registered Students: " + total
        );
    }
}
