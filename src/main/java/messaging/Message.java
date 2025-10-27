package messaging;

import java.time.Instant;
import java.util.UUID;

public class Message {

    private final UUID messageId;
    private final UUID senderId;
    private final String content;
    private final Instant sentAt;

    public Message(UUID senderId, String content) {
        if (senderId == null)
            throw new IllegalArgumentException("senderId cannot be null");
        if (content == null)
            throw new IllegalArgumentException("content cannot be null");
        this.messageId = UUID.randomUUID();
        this.senderId = senderId;
        this.content = content;
        this.sentAt = Instant.now();
    }

    public UUID getMessageId() {
        return messageId;
    }

    public UUID getSenderId() {
        return senderId;
    }

    public String getContent() {
        return content;
    }

    public Instant getSentAt() {
        return sentAt;
    }
}