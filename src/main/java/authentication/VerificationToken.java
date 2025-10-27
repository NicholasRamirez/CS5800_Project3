package authentication;

import java.time.Instant;
import java.util.UUID;

public class VerificationToken {

    private String token;
    private UUID userId;
    private Instant createdAt;
    private Instant expiresAt;
    private boolean used;

    public VerificationToken(String token, UUID userId, Instant createdAt, Instant expiresAt, boolean used) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("Token cannot be null or empty");
        }
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        if (createdAt == null || expiresAt == null) {
            throw new IllegalArgumentException("Timestamps cannot be null");
        }
        if (!expiresAt.isAfter(createdAt)) {
            throw new IllegalArgumentException("Expiry must be after creation time");
        }

        this.token = token;
        this.userId = userId;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.used = used;
    }

    // Getters for Testing
    public String getToken() {
        return token;
    }

    public UUID getUserId() {
        return userId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public boolean isUsed() {
        return used;
    }

    public boolean validate() {
        Instant now = Instant.now();
        // Token is valid if not used, not expired, or token string is not null/empty.
        return !used && token != null && !token.isEmpty() && now.isBefore(expiresAt);
    }

    public void expire() {
        used = true;
        expiresAt = Instant.now();
    }
}