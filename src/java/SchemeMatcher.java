import java.util.*;

public class SchemeMatcher {

    public List<String> getMatchingSchemes(User user) {
        List<String> matchedSchemes = new ArrayList<>();

        
        if (user.getAge() < 18) {
            matchedSchemes.add("PM CARES for Children Scheme");
        }

        
        if (user.getGender().equalsIgnoreCase("female") && user.getAge() < 21) {
            matchedSchemes.add("Sukanya Samriddhi Account");
        }

        
        if (user.getAge() >= 60) {
            matchedSchemes.add("Senior Citizens Savings Scheme");
        }

        
        if (user.getIncome() < 300000) {
            matchedSchemes.add("Public Provident Fund");
        }

       
        if (user.getEmploymentStatus().equalsIgnoreCase("Employed")) {
            matchedSchemes.add("National Savings Certificate");
        }

        
        if (user.getAge() >= 18) {
            matchedSchemes.add("Post Office Savings Account");
        }

        
        if (user.getIncome() >= 150000 && user.getAge() >= 18) {
            matchedSchemes.add("Recurring Deposit Account");
        }

        
        if (user.getIncome() >= 200000 && user.getAge() >= 18) {
            matchedSchemes.add("Time Deposit");
        }

        
        if (user.getIncome() >= 50000 && user.getAge() >= 18) {
            matchedSchemes.add("Monthly Income Scheme");
        }

        
        if (user.getIncome() >= 100000 && user.getAge() >= 18) {
            matchedSchemes.add("Kisan Vikas Patra");
        }

        if (user.getGender().equalsIgnoreCase("female") && user.getAge() >= 18) {
            matchedSchemes.add("Mahila Samman Savings Certificate");
        }

        
        if (user.getAge() >= 60 && user.getIncome() < 500000) {
            matchedSchemes.add("Senior Citizens Savings Scheme");
        }

        
        if (user.getAge() < 18 && user.getIncome() < 50000) {
            matchedSchemes.add("PM CARES for Children Scheme");
        }

       
        if (user.getIncome() >= 100000 && user.getAge() >= 18) {
            matchedSchemes.add("Post Office Time Deposit");
        }

       
        if (user.getIncome() < 100000 && user.getAge() >= 18) {
            matchedSchemes.add("Public Provident Fund");
        }

        
        if (user.getIncome() >= 120000 && user.getAge() >= 18) {
            matchedSchemes.add("Recurring Deposit Account");
        }

        
        if (user.getGender().equalsIgnoreCase("female") && user.getAge() <= 10) {
            matchedSchemes.add("Sukanya Samriddhi Scheme");
        }

        
        if (user.getIncome() < 1000000) {
            matchedSchemes.add("Tax Saving Bonds");
        }

       
        if (user.getEmploymentStatus().equalsIgnoreCase("Self-Employed") && user.getIncome() > 500000) {
            matchedSchemes.add("Business Growth Scheme");
        }

        return matchedSchemes;
    }
}
