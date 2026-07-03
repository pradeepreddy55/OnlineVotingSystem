package model;

public class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int year;
    private String username;
    private String password;
    private String securityQuestion;
    private String securityAnswer;

    public Student(int studentId, String studentName, String department, int year, String username,
                   String password, String securityQuestion, String securityAnswer) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.year = year;
        this.username = username;
        this.password = password;
        this.securityQuestion = securityQuestion;
        this.securityAnswer = securityAnswer;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSecurityQuestion() {
        return securityQuestion;
    }

    public void setSecurityQuestion(String securityQuestion) {
        this.securityQuestion = securityQuestion;
    }

    public String getSecurityAnswer() {
        return securityAnswer;
    }

    public void setSecurityAnswer(String securityAnswer) {
        this.securityAnswer = securityAnswer;
    }
    public void displayProfile() {
        System.out.println("\n===== Student Profile =====");
        System.out.println("Student ID        : " + studentId);
        System.out.println("Student Name      : " + studentName);
        System.out.println("Department        : " + department);
        System.out.println("Year              : " + year);
        System.out.println("Username          : " + username);
        System.out.println("Security Question : " + securityQuestion);
    }
    @Override
    public String toString() {
        return studentId + "," +
                studentName + "," +
                department + "," +
                year + "," +
                username + "," +
                password + "," +
                securityQuestion + "," +
                securityAnswer;
    }

}
