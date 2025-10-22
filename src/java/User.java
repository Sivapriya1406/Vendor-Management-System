public class User {
    private String name;
    private int age;
    private String gender;
    private String employmentStatus; // ✅ New field
    private double income;
    private String phone;
    private int userId;
   
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getEmploymentStatus() { return employmentStatus; }  // ✅ Added
    public void setEmploymentStatus(String employmentStatus) { this.employmentStatus = employmentStatus; }

    public double getIncome() { return income; }
    public void setIncome(double income) { this.income = income; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public int getUserId() {
        return userId;
    }
    public int getId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
