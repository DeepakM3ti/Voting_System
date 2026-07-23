package voting;

public class Candidate {

    private String partyName;
    private String candidateName;

    public Candidate(String partyName, String candidateName) {
        this.partyName = partyName;
        this.candidateName = candidateName;
    }

    public String getPartyName() {
        return partyName;
    }

    public String getCandidateName() {
        return candidateName;
    }
}