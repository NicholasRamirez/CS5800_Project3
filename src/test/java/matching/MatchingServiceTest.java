package matching;
import messaging.ChatThread;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class MatchingServiceTest {

    @Test
    void mutualLikeCreatesMatchSuccessfully() {
        MatchingService service = new MatchingService();
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();

        service.recordLike(a, b);
        service.recordLike(b, a);
        assertTrue(service.isMutualLike(a, b));

        Match match = service.createMatch(a, b);
        assertNotNull(match);
        assertEquals(2, match.getParticipants().size());
    }

    @Test
    void cannotCreateMatchWithoutMutualLike() {
        MatchingService service = new MatchingService();
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();

        service.recordLike(a, b);
        assertThrows(IllegalStateException.class, () -> service.createMatch(a, b));
    }

    @Test
    void openChatReturnsNewThread() {
        MatchingService service = new MatchingService();
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();

        service.recordLike(a, b);
        service.recordLike(b, a);
        Match match = service.createMatch(a, b);

        ChatThread chat = service.openChat(match.getMatchId());
        assertNotNull(chat);
        assertEquals(2, chat.getParticipants().size());
    }
}
