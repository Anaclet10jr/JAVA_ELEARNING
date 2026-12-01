
package sms.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class StudentDAO {

    // 1. REGISTER STUDENT
    public boolean addStudent(String id, String name, String course) {

        String sql = "INSERT INTO students "
                   + "(student_id, student_name, course) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, id);
            pst.setString(2, name);
            pst.setString(3, course);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error saving student: " + e.getMessage());
            return false;
        }
    }

    // 2. VIEW ALL STUDENTS
    public DefaultTableModel getAllStudents() {

        DefaultTableModel model = new DefaultTableModel(
            new String[]{"Student ID", "Student Name", "Course"}, 0
        );

        String sql = "SELECT * FROM students";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                String id = rs.getString("student_id");
                String name = rs.getString("student_name");
                String course = rs.getString("course");

                model.addRow(new Object[]{id, name, course});
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving students: " + e.getMessage());
        }

        return model;
    }

    // 3. UPDATE STUDENT
    public boolean updateStudent(String id, String name, String course) {

        String sql = "UPDATE students SET student_name = ?, "
                   + "course = ? WHERE student_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, course);
            pst.setString(3, id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating student: " + e.getMessage());
            return false;
        }
    }

    // 4. DELETE STUDENT
    public boolean deleteStudent(String id) {

        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }

    // 5. SEARCH STUDENT BY ID OR NAME
    public DefaultTableModel searchStudent(String keyword) {

        DefaultTableModel model = new DefaultTableModel(
            new String[]{"Student ID", "Student Name", "Course"}, 0
        );

        String sql = "SELECT * FROM students "
                   + "WHERE student_id LIKE ? OR student_name LIKE ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "%" + keyword + "%");
            pst.setString(2, "%" + keyword + "%");

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getString("student_id"),
                        rs.getString("student_name"),
                        rs.getString("course")
                    });
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching students: " + e.getMessage());
        }

        return model;
    }
}
