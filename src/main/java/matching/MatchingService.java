package matching;


import messaging.ChatThread;
import java.util.*;

public class MatchingService {

    // Liker -> set of liked userIds
    private final Map<UUID, Set<UUID>> likes = new HashMap<>();

    // MatchId -> Match
    private final Map<UUID, Match> matchesById = new HashMap<>();

    // Normalized pair key -> matchId (normalize a,b so key is order-independent)
    private final Map<String, UUID> matchKeyIndex = new HashMap<>();

    public void recordLike(UUID likerId, UUID likedId) {
        requireUser(likerId, "likerId");
        requireUser(likedId, "likedId");
        if (likerId.equals(likedId))
            throw new IllegalArgumentException("A user cannot like themselves");

        likes.computeIfAbsent(likerId, k -> new HashSet<>()).add(likedId);
    }

    public boolean isMutualLike(UUID a, UUID b) {
        requireUser(a, "a");
        requireUser(b, "b");
        return likes.getOrDefault(a, Collections.emptySet()).contains(b)
                && likes.getOrDefault(b, Collections.emptySet()).contains(a);
    }

    public Match createMatch(UUID a,UUID b) {
        requireUser(a, "a");
        requireUser(b, "b");
        if (a.equals(b))
            throw new IllegalArgumentException("Match requires two distinct users");
        if (!isMutualLike(a, b))
            throw new IllegalStateException("Cannot create match without mutual like");

        String key = normalizedKey(a, b);
        UUID existingId = matchKeyIndex.get(key);
        if (existingId != null)
            return matchesById.get(existingId);

        UUID matchId = UUID.randomUUID();
        Match match = new Match(matchId, Set.of(a, b));
        matchesById.put(matchId, match);
        matchKeyIndex.put(key, matchId);
        return match;
    }

    public ChatThread openChat(UUID matchId) {
        if (matchId == null)
            throw new IllegalArgumentException("matchId cannot be null");
        Match match = matchesById.get(matchId);
        if (match == null)
            throw new NoSuchElementException("Match not found: " + matchId);
        if (!match.isActive())
            throw new IllegalStateException("Cannot open chat for inactive match");

        return new ChatThread(UUID.randomUUID(), match.getParticipants());
    }

    public void triggerNotification(UUID matchId) {
        if (matchId == null) throw new IllegalArgumentException("matchId cannot be null");
        // placeholder hook: integrate with your User.receiveNotification(...) later if desired
        // e.g., lookup participants and send "It's a match!" message
    }

    private static void requireUser(UUID id, String name) {
        if (id == null)
            throw new IllegalArgumentException("id cannot be null");
    }

    private static String normalizedKey(UUID a, UUID b) {
        int compare = a.toString().compareTo(b.toString());
        return (compare <0) ? a + "|" + b : b + "|" + a;
    }

    // --- (optional) getters for tests ---
    public Optional<Match> getMatch(UUID matchId) {
        return Optional.ofNullable(matchesById.get(matchId));
    }
}