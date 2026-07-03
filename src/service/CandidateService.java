package service;
import model.Candidate;
import java.util.HashMap;
import java.util.Scanner;
public class CandidateService {
    private HashMap<Integer, Candidate> candidates;
    private Scanner sc;

    //constructor
    public CandidateService(HashMap<Integer, Candidate> candidates) {
        this.candidates = candidates;
        this.sc = new Scanner(System.in);
    }

    //method
    public void addCandidate() {

        System.out.println("\n========== Add Candidate ==========");

        System.out.print("Enter Candidate ID: ");
        int candidateId = sc.nextInt();
        sc.nextLine();

        if (candidates.containsKey(candidateId)) {
            System.out.println("Candidate ID already exists.");
            return;
        }

        System.out.print("Enter Candidate Name: ");
        String candidateName = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Position: ");
        String position = sc.nextLine();

        Candidate candidate = new Candidate(
                candidateId,
                candidateName,
                department,
                position,
                0
        );

        candidates.put(candidateId, candidate);

        System.out.println("\nCandidate Added Successfully.");
    }

    //method 2
    public void updateCandidate() {

        System.out.println("\n========== Update Candidate ==========");

        System.out.print("Enter Candidate ID: ");
        int candidateId = sc.nextInt();
        sc.nextLine();

        if (!candidates.containsKey(candidateId)) {
            System.out.println("Candidate Not Found.");
            return;
        }

        Candidate candidate = candidates.get(candidateId);

        System.out.print("Enter New Candidate Name: ");
        candidate.setCandidateName(sc.nextLine());

        System.out.print("Enter New Department: ");
        candidate.setDepartment(sc.nextLine());

        System.out.print("Enter New Position: ");
        candidate.setPosition(sc.nextLine());

        System.out.println("\nCandidate Updated Successfully.");
    }

    //method 3
    public void removeCandidate() {

        System.out.println("\n========== Remove Candidate ==========");

        System.out.print("Enter Candidate ID: ");
        int candidateId = sc.nextInt();

        if (candidates.remove(candidateId) != null) {
            System.out.println("Candidate Removed Successfully.");
        } else {
            System.out.println("Candidate Not Found.");
        }

    }

    //method 4
    public void searchCandidate() {

        System.out.println("\n========== Search Candidate ==========");

        System.out.print("Enter Candidate ID: ");
        int candidateId = sc.nextInt();

        Candidate candidate = candidates.get(candidateId);

        if (candidate != null) {
            candidate.displayCandidate();
        } else {
            System.out.println("Candidate Not Found.");
        }

    }

    //method 5
    public void displayCandidates() {

        System.out.println("\n========== Candidate List ==========");

        if (candidates.isEmpty()) {
            System.out.println("No Candidates Available.");
            return;
        }

        for (Candidate candidate : candidates.values()) {

            candidate.displayCandidate();

            System.out.println("----------------------------------");

        }

    }

}
