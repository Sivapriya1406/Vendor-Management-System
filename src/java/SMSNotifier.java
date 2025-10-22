import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SMSNotifier {

    
    public static final String ACCOUNT_SID = "ACac52e32d3d67b23a3f28d851162cf635";
    public static final String AUTH_TOKEN = "04d51190a0eb8215a3bdc295f7a50b2d";
    public static final String TWILIO_NUMBER = "+18653770679";

    public SMSNotifier() {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
    }

  
    public void sendSMS(String toPhone, String messageBody) {
        System.out.println("📤 Sending SMS to: " + toPhone);
        System.out.println("📨 Message: " + messageBody);

        Message message = Message.creator(
                new com.twilio.type.PhoneNumber(toPhone),
                new com.twilio.type.PhoneNumber(TWILIO_NUMBER),
                messageBody
        ).create();

        System.out.println("✅ SMS Sent to " + toPhone + " | SID: " + message.getSid());
    }

   
  public int getUserIdByPhone(String phone) {
    int userId = 0;
    try (Connection conn = DButil.getConnection();
         PreparedStatement ps = conn.prepareStatement("SELECT user_id FROM user_profile WHERE PHONE_NUMBER = ?")) {

        ps.setString(1, phone.trim());
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            userId = rs.getInt("user_id");
        } else {
            System.out.println("⚠️ No user found for phone number: " + phone);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    System.out.println("📱 User ID for phone " + phone + ": " + userId); // Add this line for debugging
    return userId;
}



   
    public void insertSchemeTracking(String phone, String matchedScheme) {
        int userId = getUserIdByPhone(phone);

        if (userId <= 0) {
            System.out.println("❌ User ID not found for phone: " + phone);
            return;
        }

        try (Connection conn = DButil.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO scheme_tracking (user_id, scheme_name) VALUES (?, ?)")) {

            ps.setInt(1, userId);
            ps.setString(2, matchedScheme);

            ps.executeUpdate();
            System.out.println("✅ scheme_tracking updated for user_id: " + userId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
