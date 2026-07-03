package service;
import model.Student;
import utility.Validation;
import java.util.HashMap;
import java.util.Scanner;

public class StudentService {
    private HashMap<String, Student> students;
    private Scanner sc;
    public StudentService(HashMap<String, Student> students) {
        this.students = students;
        this.sc = new Scanner(System.in);
    }

    //method 1
    public void registerStudent() {
        System.out.println("\n===== Student Registration =====");
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        System.out.print("Enter Year: ");
        int year = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        if (students.containsKey(username)) {
            System.out.println("Username already exists!");
            return;
        }
        String password;
        while (true) {
            System.out.print("Enter Password: ");
            password = sc.nextLine();

            if (Validation.isValidPassword(password)) {
                break;
            } else {
                System.out.println("Invalid Password!");
                System.out.println("Password must contain:");
                System.out.println("- Minimum 8 characters");
                System.out.println("- One uppercase letter");
                System.out.println("- One lowercase letter");
                System.out.println("- One digit");
                System.out.println("- One special character");
            }
        }
        System.out.print("Enter Security Question: ");
        String securityQuestion = sc.nextLine();
        System.out.print("Enter Security Answer: ");
        String securityAnswer = sc.nextLine();
        Student student = new Student(
                studentId,
                studentName,
                department,
                year,
                username,
                password,
                securityQuestion,
                securityAnswer
        );
        students.put(username, student);
        System.out.println("\nStudent Registered Successfully!");
    }

    //method 2
    public Student loginStudent() {
        System.out.println("\n========== Student Login ==========");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();
        if (students.containsKey(username)) {
            Student student = students.get(username);
            if (student.getPassword().equals(password)) {
                System.out.println("\nLogin Successful!");
                return student;
            } else {
                System.out.println("\nIncorrect Password!");
            }
        } else {
            System.out.println("\nUsername not found!");
        }
        return null;

    }

    //method 3
    public void viewProfile(Student student) {

        if (student != null) {
            student.displayProfile();
        } else {
            System.out.println("No student is logged in.");
        }

    }

    //method 4
    public void changePassword(Student student) {

        if (student == null) {
            System.out.println("Please login first.");
            return;
        }

        System.out.print("Enter Old Password: ");
        String oldPassword = sc.nextLine();

        if (!student.getPassword().equals(oldPassword)) {
            System.out.println("Old Password is incorrect.");
            return;
        }

        while (true) {

            System.out.print("Enter New Password: ");
            String newPassword = sc.nextLine();

            if (Validation.isValidPassword(newPassword)) {

                student.setPassword(newPassword);

                System.out.println("Password Changed Successfully.");

                break;

            } else {

                System.out.println("Invalid Password!");
                System.out.println("Password must contain:");
                System.out.println("- Minimum 8 characters");
                System.out.println("- One uppercase letter");
                System.out.println("- One lowercase letter");
                System.out.println("- One digit");
                System.out.println("- One special character");
            }
        }

    }

    //method 5
    public void forgotPassword() {

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        if (!students.containsKey(username)) {
            System.out.println("Username not found.");
            return;
        }

        Student student = students.get(username);

        System.out.println("Security Question: " + student.getSecurityQuestion());

        System.out.print("Enter Security Answer: ");
        String answer = sc.nextLine();

        if (!student.getSecurityAnswer().equalsIgnoreCase(answer)) {
            System.out.println("Incorrect Security Answer.");
            return;
        }
        while (true) {
            System.out.print("Enter New Password: ");
            String newPassword = sc.nextLine();
            if (Validation.isValidPassword(newPassword)) {
                student.setPassword(newPassword);
                System.out.println("Password Reset Successfully.");
                break;
            } else {
                System.out.println("Invalid Password!");
            }
        }
    }
}
