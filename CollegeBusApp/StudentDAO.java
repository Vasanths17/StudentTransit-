// StudentDAO.java
// ...implement student data access object here...
import java.sql.*;
import java.util.*;

public class StudentDAO {

    // Insert student
    public void addStudent(Student s) {
        String sql = "INSERT INTO students (name, boarding_point, route_number, bus_timing) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getBoardingPoint());
            ps.setString(3, s.getRouteNumber());
            ps.setString(4, s.getBusTiming());
            int affected = ps.executeUpdate();

            if (affected == 0) {
                System.out.println("Insert failed.");
                return;
            }
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) s.setStudentId(keys.getInt(1));
            }
            System.out.println("Student added with ID " + s.getStudentId());
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
        }
    }

    // Search by boarding point and print grouped by route+timing
    public List<Student> searchByBoardingPoint(String point) {
        String sql = "SELECT student_id, name, route_number, bus_timing FROM students WHERE boarding_point = ?";
        List<Student> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, point);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = new Student();
                    s.setStudentId(rs.getInt("student_id"));
                    s.setName(rs.getString("name"));
                    s.setBoardingPoint(point);
                    s.setRouteNumber(rs.getString("route_number"));
                    s.setBusTiming(rs.getString("bus_timing"));
                    list.add(s);
                }
            }
        } catch (SQLException e) {
            System.err.println("Search error: " + e.getMessage());
        }
        return list;
    }

    // Get all distinct boarding points (optionally with count)
    public List<String> getAllBoardingPoints() {
        String sql = "SELECT DISTINCT boarding_point FROM students ORDER BY boarding_point";
        List<String> points = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) points.add(rs.getString("boarding_point"));
        } catch (SQLException e) {
            System.err.println("Error listing boarding points: " + e.getMessage());
        }
        return points;
    }
}
