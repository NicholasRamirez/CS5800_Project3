package discovery;

import java.util.UUID;

public class CandidateProfile {

    private final UUID candidateId;
    private final String summary;

    public CandidateProfile(UUID candidateId, String summary) {
        if (candidateId == null) {
            throw new IllegalArgumentException("candidateId cannot be null");
        }
        this.candidateId = candidateId;
        // Coerce null to empty; trim non null
        this.summary = (summary == null) ? "" : summary.trim();
    }

    public UUID getCandidateId() {
        return candidateId;
    }

    public String getSummary() {
        return summary;
    }
}