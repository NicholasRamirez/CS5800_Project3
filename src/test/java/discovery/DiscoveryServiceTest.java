package discovery;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class DiscoveryServiceTest {

    private static Map<UUID, String> pool(UUID... ids) {
        var map = new LinkedHashMap<UUID, String>();
        for (UUID id : ids) map.put(id, "Summary for " + id);
        return map;
    }

    @Test
    void constructorRejectsNullOrEmptyPool() {
        assertThrows(IllegalArgumentException.class, () ->
                new DiscoveryService(null));
        assertThrows(IllegalArgumentException.class, () ->
                new DiscoveryService(Map.of()));
    }

    @Test
    void getNextCandidateReturnsFirstInOrder_whenUserNotInPool() {
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        var discService = new DiscoveryService(pool(a, b));

        UUID user = UUID.randomUUID();
        CandidateProfile first = discService.getCandidateProfile(user);

        assertEquals(a, first.getCandidateId());
        assertTrue(first.getSummary().startsWith("Summary for "));
    }

    @Test
    void getNextCandidateSkipsSelf_whenUserIsInPool() {
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        // Make user the first entry so we can see it being skipped
        UUID user = a;

        var discService = new DiscoveryService(pool(user, b));
        CandidateProfile next = discService.getCandidateProfile(user);

        assertEquals(b, next.getCandidateId()); // skipped self
    }

    @Test
    void getNextCandidateAdvancesCursorAndCycles() {
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        UUID c = UUID.randomUUID();

        var discService = new DiscoveryService(pool(a, b, c));
        UUID user = UUID.randomUUID();

        // 1st call
        assertEquals(a, discService.getCandidateProfile(user).getCandidateId());
        // 2nd call
        assertEquals(b, discService.getCandidateProfile(user).getCandidateId());
        // 3rd call
        assertEquals(c, discService.getCandidateProfile(user).getCandidateId());
        // 4th call (reset)
        assertEquals(a, discService.getCandidateProfile(user).getCandidateId());
    }

    @Test
    void recordPassExcludesCandidateFromFutureResults() {
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        UUID c = UUID.randomUUID();

        var discService = new DiscoveryService(pool(a, b, c));
        UUID user = UUID.randomUUID();

        // First candidate is a
        assertEquals(a, discService.getCandidateProfile(user).getCandidateId());

        // Pass on b
        discService.recordPass(user, b);

        // Next should be c
        assertEquals(c, discService.getCandidateProfile(user).getCandidateId());
    }
}