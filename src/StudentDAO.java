import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    private static final String URL =
            "jdbc:mysql://localhost:3306/student_db";

    private static final String USER = "root";

    private static final String PASSWORD = "1234";

    public static void addStudent(int id, String name, int age) {

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            String sql =
                    "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setInt(1, id);
            stmt.setString(2, name);
            stmt.setInt(3, age);

            stmt.executeUpdate();

            System.out.println("Student added successfully!");

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent(int id, String name, int age) {
        String sql =
                "UPDATE students SET name = ?, age = ? WHERE id = ?";

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setInt(3, id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewStudents() {
        String sql = "SELECT * FROM students";

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            System.out.println("\n===== Students =====");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Name: " + rs.getString("name") +
                                " | Age: " + rs.getInt("age")
                );
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}