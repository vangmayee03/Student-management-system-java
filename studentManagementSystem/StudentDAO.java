import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public static void addStudent(int id, String name, String department) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO students(id, name, department) VALUES(?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, department);

            ps.executeUpdate();
            System.out.println("Student added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM students");

            System.out.println("\nID | Name | Department");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("department")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
