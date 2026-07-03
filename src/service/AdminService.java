package service;
import model.Candidate;
import java.util.HashMap;
import java.util.Scanner;

public class AdminService {
    private HashMap<Integer, Candidate> candidates;
    private Scanner sc = new Scanner(System.in);

    //constructor
    public AdminService(HashMap<Integer, Candidate> candidates) {
        this.candidates = candidates;
    }

    //method
    public boolean adminLogin() {

        System.out.println("\n========== Admin Login ==========");

        System.out.print("Enter Admin Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Admin Password: ");
        String password = sc.nextLine();

        if (username.equals("admin") && password.equals("admin123")) {

            System.out.println("\nAdmin Login Successful.");

            return true;

        } else {

            System.out.println("\nInvalid Admin Username or Password.");

            return false;

        }

    }

    //method 2
    public void viewTotalVotes() {

        System.out.println("\n========== Total Votes ==========");

        if (candidates.isEmpty()) {
            System.out.println("No Candidates Available.");
            return;
        }

        for (Candidate candidate : candidates.values()) {

            System.out.println("Candidate ID   : " + candidate.getCandidateId());
            System.out.println("Candidate Name : " + candidate.getCandidateName());
            System.out.println("Votes          : " + candidate.getVoteCount());
            System.out.println("------------------------------------");

        }

    }

    //method 3
    public void displayWinner() {

        if (candidates.isEmpty()) {
            System.out.println("No Candidates Available.");
            return;
        }

        Candidate winner = null;

        for (Candidate candidate : candidates.values()) {

            if (winner == null ||
                    candidate.getVoteCount() > winner.getVoteCount()) {

                winner = candidate;

            }

        }

        System.out.println("\n========== Winner ==========");

        winner.displayCandidate();

    }

    //method 4
    public void displayRunnerUp() {

        if (candidates.size() < 2) {
            System.out.println("Runner-Up cannot be determined.");
            return;
        }

        Candidate winner = null;
        Candidate runnerUp = null;

        for (Candidate candidate : candidates.values()) {

            if (winner == null || candidate.getVoteCount() > winner.getVoteCount()) {

                runnerUp = winner;
                winner = candidate;

            } else if (runnerUp == null ||
                    candidate.getVoteCount() > runnerUp.getVoteCount()) {

                if (candidate != winner) {
                    runnerUp = candidate;
                }

            }

        }

        System.out.println("\n========== Runner-Up ==========");

        if (runnerUp != null) {
            runnerUp.displayCandidate();
        } else {
            System.out.println("Runner-Up not found.");
        }

    }
}
