package matching;

import java.time.Instant;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class Match {

    private final UUID matchId;
    private final Instant createdAt;
    private boolean active;
    private final Set<UUID> participants; // exactly 2 users

    public Match(UUID matchId, Set<UUID> participants) {
        if (matchId == null) throw new IllegalArgumentException("matchId cannot be null");
        if (participants == null || participants.size() != 2)
            throw new IllegalArgumentException("participants must contain exactly two user IDs");
        this.matchId = matchId;
        this.createdAt = Instant.now();
        this.active = true;
        this.participants = Set.copyOf(participants);
    }

    public UUID getMatchId() {
        return matchId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public Set<UUID> getParticipants() {
        return participants;
    }

    // Deactivates the match. (You can later enforce that only a participant may unmatch.)
    public void unmatch(UUID byUserId) {
        if (byUserId == null) throw new IllegalArgumentException("byUserId cannot be null");
        if (!participants.contains(byUserId)) throw new IllegalArgumentException("byUserId is not a participant in this match");
        this.active = false;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Match)) return false;
        Match m = (Match) obj;
        return Objects.equals(matchId, m.matchId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matchId);
    }
}