package messaging;

import java.util.*;

public class NotificationService {

    private final Map<UUID, List<String>> notificationsByUser = new HashMap<>();

    public void notifyNewMatch(UUID userId, UUID matchId) {
        require(userId, "userId");
        require(matchId, "matchId");
        add(userId, "New_Match: " + matchId);
    }

    public void notifyMessage(UUID userId, UUID threadId) {
        require(userId, "userId");
        require(threadId, "threadId");
        add(userId, "New_Message: " + threadId);
    }

    private void add(UUID userId, String payload) {
        notificationsByUser.computeIfAbsent(userId, k -> new ArrayList<>()).add(payload);
    }

    private static void require(UUID id, String name) {
        if (id == null)
            throw new IllegalArgumentException(name + " cannot be null");
    }

    // For Testing
    public List<String> getNotifications(UUID userId) {
        return Collections.unmodifiableList(
                notificationsByUser.getOrDefault(userId, Collections.emptyList()));
    }
}
