
package sms.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;

public class SearchStudentPanel extends JPanel {

    private JTextField searchField;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    public SearchStudentPanel(DefaultTableModel model) {

        this.model = model;

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Search Students");
        title.setFont(new Font("Arial", Font.BOLD, 22));

        searchField = new JTextField();

        JTable table = new JTable(model);

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JPanel searchPanel = new JPanel(new BorderLayout(10, 10));
        searchPanel.add(new JLabel("Search by ID or Name:"), BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);

        add(title, BorderLayout.NORTH);
        add(searchPanel, BorderLayout.SOUTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        searchField.addActionListener(e -> searchStudent());
    }

    private void searchStudent() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(keyword), 0, 1)
            );
        }
    }
}
