import java.sql.*;
import java.util.*;

public class StudentService {

    private Map<Integer, Student> students = new HashMap<>();

    public StudentService() {
        loadFromDB();
    }

    // ================= LOAD FROM DATABASE =================
    private void loadFromDB() {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;

            String sql = "SELECT * FROM students";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("student_id");
                String fn = rs.getString("first_name");
                String ln = rs.getString("last_name");
                String type = rs.getString("type");

                if ("FULL".equalsIgnoreCase(type)) {
                    double fee = rs.getDouble("annual_fee");
                    students.put(id, new FullTimeStudent(id, fn, ln, fee));
                } else {
                    int hrs = rs.getInt("hours");
                    double rate = rs.getDouble("rate_per_hour");
                    students.put(id, new PartTimeStudent(id, fn, ln, hrs, rate));
                }
            }
        } catch (Exception e) {
            System.out.println("DB Load Failed");
            e.printStackTrace();
        }
    }

    // ================= ADD STUDENT =================
    public void addStudent(Student s) {
        students.put(s.getId(), s);

        String sql =
            "INSERT INTO students " +
            "(student_id, first_name, last_name, type, annual_fee, hourly_fee, hours, rate_per_hour) " +
            "VALUES (?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getId());
            ps.setString(2, s.firstName);
            ps.setString(3, s.lastName);

            if (s instanceof FullTimeStudent f) {
                ps.setString(4, "FULL");
                ps.setDouble(5, f.getAnnualFee());
                ps.setNull(6, Types.DOUBLE);   // hourly_fee
                ps.setNull(7, Types.INTEGER);  // hours
                ps.setNull(8, Types.DOUBLE);   // rate_per_hour
            } else {
                PartTimeStudent p = (PartTimeStudent) s;
                ps.setString(4, "PART");
                ps.setNull(5, Types.DOUBLE);   // annual_fee
                ps.setDouble(6, p.getRatePerHour()); // hourly_fee
                ps.setInt(7, p.getHours());
                ps.setDouble(8, p.getRatePerHour());
            }

            ps.executeUpdate();
            System.out.println("Student Added");

        } catch (Exception e) {
            System.out.println("Insert Failed");
            e.printStackTrace();
        }
    }

    // ================= REMOVE STUDENT =================
    public void removeStudent(int id) {
        students.remove(id);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement("DELETE FROM students WHERE student_id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student Removed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VIEW ONE =================
    public void viewStudent(int id) {
        Student s = students.get(id);
        System.out.println(s != null ? s : "Student Not Found");
    }

    // ================= VIEW ALL =================
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students");
            return;
        }
        students.values().forEach(System.out::println);
    }

    // ================= SORT =================
    public void sortById() {
        students.values().stream()
                .sorted(Comparator.comparingInt(Student::getId))
                .forEach(System.out::println);
    }

    public void sortByFirstName() {
        students.values().stream()
                .sorted(Comparator.comparing(Student::getFirstName))
                .forEach(System.out::println);
    }
}
