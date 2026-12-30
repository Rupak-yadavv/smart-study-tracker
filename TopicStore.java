import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TopicStore {
    private static final String URL = "jdbc:mysql://localhost:3306/study_tracker";
    private static final String USER = "root";
    private static final String PASS = System.getenv("MYSQL_PASSWORD");
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static ArrayList<Topic> loadAll() {
        ArrayList<Topic> list = new ArrayList<>();
        String sql = "SELECT id, title, is_revised FROM topics ORDER BY id";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Topic(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getBoolean("is_revised")
                ));
            }
        } catch (SQLException e) {
            System.out.println("DB load error: " + e.getMessage());
        }
        return list;
    }

    public static void addTopic(String title) {
        String sql = "INSERT INTO topics (title) VALUES (?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("DB add error: " + e.getMessage());
        }
    }

    public static void markRevised(int id, boolean revised) {
        String sql = "UPDATE topics SET is_revised = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, revised);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("DB update error: " + e.getMessage());
        }
    }

    public static void deleteTopic(int id) {
        String sql = "DELETE FROM topics WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("DB delete error: " + e.getMessage());
        }
    }
}