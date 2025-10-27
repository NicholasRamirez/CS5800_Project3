package matching;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.util.*;

public class MatchTest {

    @Test
    void createsMatchSuccessfully() {
        UUID matchId = UUID.randomUUID();
        UUID userA = UUID.randomUUID();
        UUID userB = UUID.randomUUID();

        Match match = new Match(matchId, Set.of(userA, userB));

        assertEquals(matchId, match.getMatchId());
        assertNotNull(match.getCreatedAt());
        assertTrue(match.isActive());
        assertEquals(2, match.getParticipants().size());
    }

    @Test
    void unmatchDeactivatesMatch() {
        UUID userA = UUID.randomUUID();
        UUID userB = UUID.randomUUID();
        Match match = new Match(UUID.randomUUID(), Set.of(userA, userB));

        match.unmatch(userA);

        assertFalse(match.isActive());
    }

    @Test
    void unmatchByNonParticipantThrows() {
        UUID userA = UUID.randomUUID();
        UUID userB = UUID.randomUUID();
        UUID outsider = UUID.randomUUID();

        Match match = new Match(UUID.randomUUID(), Set.of(userA, userB));

        assertThrows(IllegalArgumentException.class, () ->
                match.unmatch(outsider));
    }

    @Test
    void nullMatchIdThrows() {
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () ->
                new Match(null, Set.of(a, b)));
    }

    @Test
    void participantsMustBeExactlyTwo() {
        UUID a = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () ->
                new Match(UUID.randomUUID(), Set.of(a)));
        assertThrows(IllegalArgumentException.class, () ->
                new Match(UUID.randomUUID(), Collections.emptySet()));
    }

    @Test
    void unmatchNullUserThrows() {
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        Match match = new Match(UUID.randomUUID(), Set.of(a, b));

        assertThrows(IllegalArgumentException.class, () ->
                match.unmatch(null));
    }

    @Test
    void equalsAndHashCodeWorkByMatchId() {
        UUID id = UUID.randomUUID();
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();

        Match m1 = new Match(id, Set.of(a, b));
        Match m2 = new Match(id, Set.of(a, b));

        assertEquals(m1, m2);
        assertEquals(m1.hashCode(), m2.hashCode());
    }
}