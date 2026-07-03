package main;
import database.FileService;
import model.Student;
import model.Candidate;
import model.Vote;

import service.StudentService;
import service.CandidateService;
import service.VotingService;
import service.AdminService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        // Collections
        HashMap<String, Student> students = new HashMap<>();
        HashMap<Integer, Candidate> candidates = new HashMap<>();
        HashMap<String, Boolean> votingStatus = new HashMap<>();
        ArrayList<Vote> voteHistory = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        // Service Objects
        StudentService studentService = new StudentService(students);
        CandidateService candidateService = new CandidateService(candidates);
        VotingService votingService = new VotingService(
                candidates,
                votingStatus,
                voteHistory);
        AdminService adminService = new AdminService(candidates);
        FileService fileService = new FileService();

        // Load Previous Data
        fileService.loadStudents(students);
        fileService.loadCandidates(candidates);
        fileService.loadVotes(voteHistory);

        Student currentStudent = null;
        boolean running = true;

        while (running) {

            System.out.println("\n==============================");
            System.out.println(" ONLINE VOTING SYSTEM ");
            System.out.println("==============================");
            System.out.println("1. Student Module");
            System.out.println("2. Admin Module");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    boolean studentRunning = true;
                    while (studentRunning) {
                        System.out.println("\n===== Student Module =====");
                        System.out.println("1. Register");
                        System.out.println("2. Login");
                        System.out.println("3. View Profile");
                        System.out.println("4. Change Password");
                        System.out.println("5. Forgot Password");
                        System.out.println("6. Cast Vote");
                        System.out.println("7. View Voting Status");
                        System.out.println("8. Back");
                        System.out.print("Enter your choice: ");
                        int studentChoice = sc.nextInt();
                        sc.nextLine();

                        switch (studentChoice) {

                            case 1:
                                studentService.registerStudent();
                                break;
                            case 2:
                                currentStudent = studentService.loginStudent();
                                break;
                            case 3:
                                studentService.viewProfile(currentStudent);
                                break;

                            case 4:
                                studentService.changePassword(currentStudent);
                                break;

                            case 5:
                                studentService.forgotPassword();
                                break;

                            case 6:
                                votingService.castVote(currentStudent);
                                break;

                            case 7:
                                votingService.viewVotingStatus(currentStudent);
                                break;

                            case 8:
                                System.out.println("Returning to Main Menu...");
                                studentRunning = false;
                                break;
                            default:
                                System.out.println("Invalid Choice.");
                        }
                    }

                    break;

                case 2:

                    if (adminService.adminLogin()) {
                        boolean adminRunning = true;
                        while (adminRunning) {

                            System.out.println("\n===== Admin Module =====");
                            System.out.println("1. Add Candidate");
                            System.out.println("2. Update Candidate");
                            System.out.println("3. Remove Candidate");
                            System.out.println("4. Search Candidate");
                            System.out.println("5. Display Candidates");
                            System.out.println("6. View Total Votes");
                            System.out.println("7. Display Winner");
                            System.out.println("8. Display Runner-Up");
                            System.out.println("9. Back");

                            System.out.print("Enter your choice: ");
                            int adminChoice = sc.nextInt();
                            sc.nextLine();

                            switch (adminChoice) {

                                case 1:
                                    candidateService.addCandidate();
                                    break;

                                case 2:
                                    candidateService.updateCandidate();
                                    break;

                                case 3:
                                    candidateService.removeCandidate();
                                    break;

                                case 4:
                                    candidateService.searchCandidate();
                                    break;

                                case 5:
                                    candidateService.displayCandidates();
                                    break;

                                case 6:
                                    adminService.viewTotalVotes();
                                    break;

                                case 7:
                                    adminService.displayWinner();
                                    break;

                                case 8:
                                    adminService.displayRunnerUp();
                                    break;

                                case 9:
                                    System.out.println("Returning to Main Menu...");
                                    adminRunning = false;
                                    break;

                                default:
                                    System.out.println("Invalid Admin Choice.");
                            }
                        }
                    }


                    break;

                case 3:

                    fileService.saveStudents(students);
                    fileService.saveCandidates(candidates);
                    fileService.saveVotes(voteHistory);

                    System.out.println("\nThank You for Using Online Voting System.");
                    running = false;

                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        }

    }

}
