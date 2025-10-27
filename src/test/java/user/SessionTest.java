package user;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.util.UUID;

public class SessionTest {

    // Constructor validation
    @Test
    void constructor_NullSessionId_Throws() {
        Instant now = Instant.now();
        assertThrows(IllegalArgumentException.class, () ->
                new Session(null, now, now.plusSeconds(60)));
    }

    @Test
    void constructor_NullTimestamps_Throws() {
        assertThrows(IllegalArgumentException.class, () ->
                new Session(UUID.randomUUID(), null, Instant.now().plusSeconds(60)));
        assertThrows(IllegalArgumentException.class, () ->
                new Session(UUID.randomUUID(), Instant.now(), null));
    }

    @Test
    void constructor_ExpiresAtNotAfterCreatedAt_Throws() {
        Instant now = Instant.now();
        // Equal -> invalid
        assertThrows(IllegalArgumentException.class, () ->
                new Session(UUID.randomUUID(), now, now));
        assertThrows(IllegalArgumentException.class, () ->
                new Session(UUID.randomUUID(), now, now.minusSeconds(1)));
    }

    // Validate Behavior
    @Test
    void validate_BeforeExpiry_True() {
        Instant now = Instant.now();
        var session = new Session(UUID.randomUUID(), now, now.plusSeconds(120));
        assertTrue(session.validate());
    }

    @Test
    void validate_AtOrAfterExpiry_False() {
        Instant now = Instant.now();
        var boundary = new Session(UUID.randomUUID(), now.minusSeconds(60), now);
        assertFalse(boundary.validate());

        var expired = new Session(UUID.randomUUID(), now.minusSeconds(300), now.minusSeconds(1));
        assertFalse(expired.validate());
    }
}
