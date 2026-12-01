
package sms.database;

import javax.swing.table.DefaultTableModel;

public class TestStudentDAO {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Register a test student
        boolean saved = dao.addStudent(
            "RP100",
            "Anaclet",
            "Information Technology"
        );

        if (saved) {
            System.out.println("Student saved successfully!");
        } else {
            System.out.println("Student was not saved.");
        }

        // Retrieve all students
        DefaultTableModel students = dao.getAllStudents();

        System.out.println("\nREGISTERED STUDENTS");

        for (int i = 0; i < students.getRowCount(); i++) {

            System.out.println(
                students.getValueAt(i, 0) + " | " +
                students.getValueAt(i, 1) + " | " +
                students.getValueAt(i, 2)
            );
        }
    }
}
