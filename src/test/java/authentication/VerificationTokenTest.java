package authentication;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.util.UUID;

public class VerificationTokenTest {

    private static VerificationToken newToken(Instant created, long secondsValid, boolean used) {
        return new VerificationToken(
                "ABC123",
                UUID.randomUUID(),
                created,
                created.plusSeconds(secondsValid),
                used
        );
    }

    // Constructor validation
    @Test
    void constructorNullTokenThrows() {
        Instant now = Instant.now();
        assertThrows(IllegalArgumentException.class, () ->
                new VerificationToken(null, UUID.randomUUID(), now, now.plusSeconds(60), false));
    }

    @Test
    void constructorEmptyTokenThrows() {
        Instant now = Instant.now();
        assertThrows(IllegalArgumentException.class, () ->
                new VerificationToken("", UUID.randomUUID(), now, now.plusSeconds(60), false));
    }

    @Test
    void constructorNullUserIdThrows() {
        Instant now = Instant.now();
        assertThrows(IllegalArgumentException.class, () ->
                new VerificationToken("T", null, now, now.plusSeconds(60), false));
    }

    @Test
    void constructorNullTimestampThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new VerificationToken("T", UUID.randomUUID(), null, Instant.now().plusSeconds(60), false));
        assertThrows(IllegalArgumentException.class, () ->
                new VerificationToken("T", UUID.randomUUID(), Instant.now(), null, false));
    }

    @Test
    void constructorExpiresAtNotAfterCreatedAtThrows() {
        Instant now = Instant.now();
        // Expires == created
        assertThrows(IllegalArgumentException.class, () ->
                new VerificationToken("T", UUID.randomUUID(), now, now, false));
        // Expires before created
        assertThrows(IllegalArgumentException.class, () ->
                new VerificationToken("T", UUID.randomUUID(), now, now.minusSeconds(1), false));
    }

    // Validate behavior
    @Test
    void validate_ValidUnexpiredNotUsed_ReturnsTrue() {
        Instant now = Instant.now();
        var token = newToken(now, 300, false);
        assertTrue(token.validate());
    }

    @Test
    void validate_ExpiredOrBoundaryNow_ReturnsFalse() {
        Instant now = Instant.now();
        // Boundary: expiresAt == now -> invalid
        var boundary = new VerificationToken("T", UUID.randomUUID(), now.minusSeconds(10), now, false);
        assertFalse(boundary.validate());
        // Expired: expiresAt < now -> invalid
        var expired = new VerificationToken("T", UUID.randomUUID(), now.minusSeconds(600), now.minusSeconds(1), false);
        assertFalse(expired.validate());
    }

    @Test
    void validate_Used_ReturnsFalse() {
        Instant now = Instant.now();
        var token = newToken(now, 120, true);
        assertFalse(token.validate());
    }

    @Test
    void expire_MarksUsedAndInvalidates() {
        Instant now = Instant.now();
        var token = newToken(now, 120, false);
        assertTrue(token.validate());

        token.expire();
        assertTrue(token.isUsed());
        assertFalse(token.validate());

    }
}