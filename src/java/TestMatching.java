// Updated TestMatching.java with circular scheme sending logic
import java.util.*;

public class TestMatching {
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();
        SchemeMatcher matcher = new SchemeMatcher();
        SMSNotifier notifier = new SMSNotifier();
        SchemeTrackingDAO trackingDAO = new SchemeTrackingDAO();

        System.out.println("\uD83D\uDD0D Starting circular scheme matching and SMS notification...");

        List<User> users = dao.getAllUsers();
        System.out.println("\uD83D\uDC65 Total users fetched: " + users.size());

        for (User user : users) {
            System.out.println("\n➡ Checking user: " + user.getName() + " | Phone: " + user.getPhone());

            List<String> matchedSchemes = matcher.getMatchingSchemes(user);
            List<String> sentSchemes = trackingDAO.getSentSchemesForUser(user.getUserId());

            System.out.println("\uD83D\uDCCA Matched: " + matchedSchemes);
            System.out.println("\u2709\uFE0F Already Sent: " + sentSchemes);

            // Circular Logic
            String schemeToSend = null;

            for (String scheme : matchedSchemes) {
                if (!sentSchemes.contains(scheme)) {
                    schemeToSend = scheme;
                    break;
                }
            }

            if (schemeToSend == null && !matchedSchemes.isEmpty()) {
                // All have been sent, start again
                int nextIndex = sentSchemes.size() % matchedSchemes.size();
                schemeToSend = matchedSchemes.get(nextIndex);
            }

            if (schemeToSend != null) {
                String message = "Hello " + user.getName() + ", Based on your profile, here is a recommended Post Office Scheme: " + schemeToSend;
                notifier.sendSMS(user.getPhone(), message);
                trackingDAO.saveSentScheme(user.getId(), schemeToSend);
            } else {
                System.out.println("❌ No schemes to send.");
            }
        }

        System.out.println("✅ Circular recommendation run complete.");
    }
}
