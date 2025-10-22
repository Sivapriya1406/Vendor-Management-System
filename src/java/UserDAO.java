import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();

        try (
            Connection conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "system", "priya1406"
            );
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM user_profile");
            ResultSet rs = stmt.executeQuery();
        ) {
            while (rs.next()) {
                User user = new User();
                user.setName(rs.getString("NAME"));
                user.setGender(rs.getString("GENDER"));
                user.setAge(rs.getInt("AGE"));
                user.setIncome(rs.getDouble("INCOME"));
                user.setEmploymentStatus(rs.getString("EMPLOYMENT_STATUS"));
                user.setPhone(rs.getString("PHONE_NUMBER"));

                // ✅ Print after setting the phone number
                System.out.println("Fetched phone number: " + user.getPhone());

                users.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }
}
