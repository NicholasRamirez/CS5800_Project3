package messaging;

import java.util.*;

public class MessagingService {

    private final Map<UUID, ChatThread> threads = new HashMap<>();

    // Helper for wiring tests/app: register thread so it can be sent to id
    public void registerThread(ChatThread thread) {
        if (thread == null)
            throw new IllegalArgumentException("Thread cannot be null");
        threads.put(thread.getThreadId(), thread);
    }

    public Message sendMessage(UUID threadId, UUID senderId, String content) {
        if (threadId == null)
            throw new IllegalArgumentException("ThreadId cannot be null");
        if (senderId == null)
            throw new IllegalArgumentException("SenderId cannot be null");

        ChatThread thread = threads.get(threadId);
        if (thread == null)
            throw new NoSuchElementException("ChatThread not found: " + threadId);

        Message msg = new Message(senderId, content);
        thread.addMessage(msg);
        return msg;
    }

    public Optional<ChatThread> getThread(UUID threadId) {
        return Optional.ofNullable(threads.get(threadId));
    }
}