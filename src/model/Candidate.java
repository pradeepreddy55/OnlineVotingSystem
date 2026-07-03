package model;

public class Candidate {
    private int candidateId;
    private String candidateName;
    private String department;
    private String position;
    private int voteCount;

    public Candidate(int candidateId, String candidateName, String department,
                     String position, int voteCount) {
        this.candidateId = candidateId;
        this.candidateName = candidateName;
        this.department = department;
        this.position = position;
        this.voteCount = voteCount;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }
    public void displayCandidate() {
        System.out.println("\n===== Candidate Details =====");
        System.out.println("Candidate ID   : " + candidateId);
        System.out.println("Candidate Name : " + candidateName);
        System.out.println("Department     : " + department);
        System.out.println("Position       : " + position);
        System.out.println("Vote Count     : " + voteCount);
    }
    @Override
    public String toString() {
        return candidateId + "," +
                candidateName + "," +
                department + "," +
                position + "," +
                voteCount;
    }
}
