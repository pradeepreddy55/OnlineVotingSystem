package model;

public class Vote {
    private String username;
    private int candidateId;
    private String voteDate;
    private String voteTime;

    public Vote(String username, int candidateId, String voteDate, String voteTime) {
        this.username = username;
        this.candidateId = candidateId;
        this.voteDate = voteDate;
        this.voteTime = voteTime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public String getVoteDate() {
        return voteDate;
    }

    public void setVoteDate(String voteDate) {
        this.voteDate = voteDate;
    }

    public String getVoteTime() {
        return voteTime;
    }

    public void setVoteTime(String voteTime) {
        this.voteTime = voteTime;
    }
    public void displayVote() {
        System.out.println("\n===== Vote Details =====");
        System.out.println("Student Username : " + username);
        System.out.println("Candidate ID     : " + candidateId);
        System.out.println("Vote Date        : " + voteDate);
        System.out.println("Vote Time        : " + voteTime);
    }
    @Override
    public String toString() {
        return username + "," +
                candidateId + "," +
                voteDate + "," +
                voteTime;
    }
}
