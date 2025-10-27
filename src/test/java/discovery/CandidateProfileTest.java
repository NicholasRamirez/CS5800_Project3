package discovery;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

public class CandidateProfileTest {

    @Test
    void creatingCandidateProfileStoresFields() {
        UUID id = UUID.randomUUID();
        var candidateProf = new CandidateProfile(id, "Nick * 23 * Los Angeles");
        assertEquals(id, candidateProf.getCandidateId());
        assertEquals("Nick * 23 * Los Angeles", candidateProf.getSummary());
    }

    @Test
    void nullCandidateIdThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new CandidateProfile(null, "Nick * 23 * Los Angeles"));
    }

    @Test
    void nullSummaryBecomesEmptyString() {
        UUID id = UUID.randomUUID();
        var candidateProf = new CandidateProfile(id, null);
        assertEquals("", candidateProf.getSummary());
    }
}