package messaging;

import java.time.Instant;
import java.util.*;

public class ChatThread {

    private final UUID threadId;
    private final Instant createdAt;
    private boolean archived;
    private final List<Message> messages = new ArrayList<>();
    private final Set<UUID> participants;

    public ChatThread(UUID threadId, Set<UUID> participants) {
        if (threadId == null)
            throw new IllegalArgumentException("threadId cannot be null");
        if (participants == null)
            throw new IllegalArgumentException("participants cannot be null");

        this.threadId = threadId;
        this.createdAt = Instant.now();
        this.participants = new HashSet<>(participants);
    }

    public void addMessage(Message message) {
        if (archived)
            throw new IllegalStateException("Cannot add message to archived thread");
        if (message == null)
            throw new IllegalArgumentException("Message cannot be null");
        messages.add(message);
    }

    public UUID getThreadId() {
        return threadId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public List<Message> getMessages() {
        return Collections.unmodifiableList(messages);
    }

    public void archive() {
        this.archived = true;
    }

    public Set<UUID> getParticipants() {
        return Collections.unmodifiableSet(participants);
    }
}