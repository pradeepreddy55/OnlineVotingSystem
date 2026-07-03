package service;
import model.Student;
import model.Candidate;
import model.Vote;
import exception.DuplicateVoteException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class VotingService {
    private HashMap<Integer, Candidate> candidates;
    private HashMap<String, Boolean> votingStatus;
    private ArrayList<Vote> voteHistory;
    private Scanner sc = new Scanner(System.in);

    //constructor
    public VotingService(HashMap<Integer, Candidate> candidates,
                         HashMap<String, Boolean> votingStatus,
                         ArrayList<Vote> voteHistory) {

        this.candidates = candidates;
        this.votingStatus = votingStatus;
        this.voteHistory = voteHistory;

    }

    //method
    public void castVote(Student student) {

        if (student == null) {
            System.out.println("Please login first.");
            return;
        }

        String username = student.getUsername();

        try {
            if (votingStatus.getOrDefault(username, false)) {
                throw new DuplicateVoteException("You have already voted.");
            }

        } catch (DuplicateVoteException e) {

            System.out.println(e.getMessage());
            return;

        }
        if (candidates.isEmpty()) {
            System.out.println("No candidates available.");
            return;
        }

        System.out.println("\n========== Candidate List ==========");

        for (Candidate candidate : candidates.values()) {
            candidate.displayCandidate();
            System.out.println("------------------------------");
        }

        System.out.print("Enter Candidate ID: ");
        int candidateId = sc.nextInt();

        Candidate candidate = candidates.get(candidateId);

        if (candidate == null) {
            System.out.println("Invalid Candidate ID.");
            return;
        }

        candidate.setVoteCount(candidate.getVoteCount() + 1);

        votingStatus.put(username, true);

        Vote vote = new Vote(
                username,
                candidateId,
                LocalDate.now().toString(),
                LocalTime.now().withNano(0).toString()
        );

        voteHistory.add(vote);

        System.out.println("\nVote Cast Successfully.");
    }

    //method 2
    public void viewVotingStatus(Student student) {

        if (student == null) {
            System.out.println("Please login first.");
            return;
        }

        String username = student.getUsername();

        if (votingStatus.getOrDefault(username, false)) {

            System.out.println("\nVoting Status : Already Voted");

        } else {

            System.out.println("\nVoting Status : Not Yet Voted");

        }

    }

}
