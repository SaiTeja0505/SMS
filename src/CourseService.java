import java.sql.*;

public class CourseService {

    public void addCourse(int id, String name) {
        try (Connection con = DBConnection.getConnection()) {
            try (PreparedStatement ps = con.prepareStatement("INSERT INTO courses VALUES (?,?)")) {
                ps.setInt(1, id);
                ps.setString(2, name);
                ps.executeUpdate();
                System.out.println("Course Added");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
