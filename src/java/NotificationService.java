

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;

public class NotificationService {
    public static final String ACCOUNT_SID = "ACac52e32d3d67b23a3f28d851162cf635";
    public static final String AUTH_TOKEN = "04d51190a0eb8215a3bdc295f7a50b2d";
    public static final String TWILIO_NUMBER = "+18653770679";
    public NotificationService() {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
    }

    public void sendNotification(String to, String message) {
        Message.creator(
                new com.twilio.type.PhoneNumber(to),
                new com.twilio.type.PhoneNumber(TWILIO_NUMBER),
                message
        ).create();
    }
}
