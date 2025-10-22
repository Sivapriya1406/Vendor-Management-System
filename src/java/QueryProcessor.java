public class QueryProcessor {
    public static String processQuery(String query) {
        if (query.toLowerCase().contains("interest rate")) {
            return "interest_rate";
        } else if (query.toLowerCase().contains("eligibility")) {
            return "eligibility";
        } else if (query.toLowerCase().contains("minimum deposit")) {
            return "minimum_deposit";
        }
        
        return "unknown";
    }
}
