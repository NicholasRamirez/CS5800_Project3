package user;

import java.time.Instant;
import java.util.UUID;

public class Session {

    private final UUID sessionId;
    private final Instant createdAt;
    private Instant expiresAt;

    public Session(UUID sessionId, Instant createdAt, Instant expiresAt) {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId cannot be null");
        }
        if (createdAt == null || expiresAt == null) {
            throw new IllegalArgumentException("Timestamps cannot be null");
        }
        if (!expiresAt.isAfter(createdAt)) {
            throw new IllegalArgumentException("Expiry must be After creation time");
        }

        this.sessionId = sessionId;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
    }

    public boolean validate() {
        // Session is valid if the current time is before the expiry time.
        return expiresAt != null && Instant.now().isBefore(expiresAt);
    }

    // Getters/Setters for Testing
    public UUID getSessionId() {
        return sessionId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }
}