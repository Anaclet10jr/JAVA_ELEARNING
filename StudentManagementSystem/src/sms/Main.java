
package sms;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import sms.database.StudentDAO;

import sms.ui.DashboardPanel;
import sms.ui.RegisterStudentPanel;
import sms.ui.ViewStudentsPanel;
import sms.ui.UpdateStudentPanel;
import sms.ui.DeleteStudentPanel;
import sms.ui.SearchStudentPanel;

public class Main extends JFrame {

    private CardLayout cardLayout;
    private JPanel content;

    private DashboardPanel dashboardPanel;

    public Main() {

        setTitle("Student Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Shared student data
        StudentDAO studentDAO = new StudentDAO();
        DefaultTableModel studentModel = studentDAO.getAllStudents();

        // Sidebar
        JPanel sidebar = new JPanel(new GridLayout(8, 1, 5, 5));
        sidebar.setBackground(new Color(30, 41, 59));
        sidebar.setPreferredSize(new Dimension(220, 700));

        JLabel title = new JLabel("  STUDENT SYSTEM");
        title.setForeground(Color.WHITE);

        JButton dashboard = new JButton("Dashboard");
        JButton register = new JButton("Register Student");
        JButton view = new JButton("View Students");
        JButton update = new JButton("Update Student");
        JButton delete = new JButton("Delete Student");
        JButton search = new JButton("Search Student");
        JButton logout = new JButton("Logout");

        sidebar.add(title);
        sidebar.add(dashboard);
        sidebar.add(register);
        sidebar.add(view);
        sidebar.add(update);
        sidebar.add(delete);
        sidebar.add(search);
        sidebar.add(logout);

        // Header
        JLabel heading = new JLabel(
            "  Student Management System"
        );

        heading.setFont(new Font("Arial", Font.BOLD, 23));

        JPanel header = new JPanel(new BorderLayout());
        header.add(heading, BorderLayout.CENTER);

        // Content screens
        cardLayout = new CardLayout();
        content = new JPanel(cardLayout);

        dashboardPanel = new DashboardPanel(studentModel);

        content.add(dashboardPanel, "dashboard");
        
        content.add(
        new RegisterStudentPanel(studentModel, studentDAO),
        "register"
        );
        
        content.add(new ViewStudentsPanel(studentModel), "view");
        content.add(new UpdateStudentPanel(studentModel), "update");
        content.add(new DeleteStudentPanel(studentModel), "delete");
        content.add(new SearchStudentPanel(studentModel), "search");

        // Navigation
        dashboard.addActionListener(e -> {
            dashboardPanel.refreshCount();
            cardLayout.show(content, "dashboard");
        });

        register.addActionListener(e ->
            cardLayout.show(content, "register")
        );

        view.addActionListener(e ->
            cardLayout.show(content, "view")
        );

        update.addActionListener(e ->
            cardLayout.show(content, "update")
        );

        delete.addActionListener(e ->
            cardLayout.show(content, "delete")
        );

        search.addActionListener(e ->
            cardLayout.show(content, "search")
        );

        // Logout
        logout.addActionListener(e -> {

            int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit Application",
                JOptionPane.YES_NO_OPTION
            );

            if (answer == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        add(sidebar, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Main());
    }
}
