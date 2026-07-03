package database;
import model.Student;
import model.Candidate;
import model.Vote;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class FileService {
    private final String STUDENT_FILE = "data/students.txt";
    private final String CANDIDATE_FILE = "data/candidates.txt";
    private final String VOTE_FILE = "data/votes.txt";

    //method 1
    public void saveStudents(HashMap<String, Student> students) {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter(STUDENT_FILE));

            for (Student student : students.values()) {

                writer.write(student.toString());

                writer.newLine();

            }

            writer.close();

            System.out.println("Student data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving student data.");

        }

    }

    //method 2
    public void loadStudents(HashMap<String, Student> students) {

        try {

            File file = new File(STUDENT_FILE);

            if (!file.exists()) {
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Student student = new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        data[4],
                        data[5],
                        data[6],
                        data[7]
                );

                students.put(student.getUsername(), student);

            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error loading student data.");

        }

    }

    //method 3
    public void saveCandidates(HashMap<Integer, Candidate> candidates) {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter(CANDIDATE_FILE));

            for (Candidate candidate : candidates.values()) {

                writer.write(candidate.toString());

                writer.newLine();

            }

            writer.close();

            System.out.println("Candidate data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving candidate data.");

        }

    }

    //method 4
    public void loadCandidates(HashMap<Integer, Candidate> candidates) {

        try {

            File file = new File(CANDIDATE_FILE);

            if (!file.exists()) {
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Candidate candidate = new Candidate(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        data[3],
                        Integer.parseInt(data[4])
                );

                candidates.put(candidate.getCandidateId(), candidate);

            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error loading candidate data.");

        }

    }

    //method 5
    public void saveVotes(ArrayList<Vote> voteHistory) {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter(VOTE_FILE));

            for (Vote vote : voteHistory) {

                writer.write(vote.toString());

                writer.newLine();

            }

            writer.close();

            System.out.println("Vote data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving vote data.");

        }

    }

    //method 6
    public void loadVotes(ArrayList<Vote> voteHistory) {

        try {

            File file = new File(VOTE_FILE);

            if (!file.exists()) {
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Vote vote = new Vote(
                        data[0],
                        Integer.parseInt(data[1]),
                        data[2],
                        data[3]
                );

                voteHistory.add(vote);

            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error loading vote data.");

        }

    }
}
