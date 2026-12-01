
package sms.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewStudentsPanel extends JPanel {

    public ViewStudentsPanel(DefaultTableModel model) {

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Registered Students");
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JTable table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
}
