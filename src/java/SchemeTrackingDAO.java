import java.sql.*;
import java.util.*;

public class SchemeTrackingDAO {
    private Connection conn;

    public SchemeTrackingDAO() {
       
        conn = DButil.getConnection();
    }

    public List<String> getSentSchemesForUser(int userId) {
        List<String> sent = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT scheme_name FROM scheme_tracking WHERE user_id = ? ORDER BY sent_at ASC"
            );
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                sent.add(rs.getString("scheme_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sent;
    }

    public void saveSentScheme(int userId, String schemeName) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO scheme_tracking (user_id, scheme_name, sent_at) VALUES (?, ?, SYSDATE)"
            );
            ps.setInt(1, userId);
            ps.setString(2, schemeName);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
