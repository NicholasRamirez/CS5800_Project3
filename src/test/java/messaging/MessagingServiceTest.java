package messaging;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class MessagingServiceTest {

    @Test
    void sendMessageSuccessfullyAddsToThread() {
        MessagingService service = new MessagingService();
        UUID userA = UUID.randomUUID();
        UUID userB = UUID.randomUUID();
        ChatThread thread = new ChatThread(UUID.randomUUID(), Set.of(userA, userB));
        service.registerThread(thread);

        Message msg = service.sendMessage(thread.getThreadId(), userA, "Hello there!");

        assertNotNull(msg.getMessageId());
        assertEquals("Hello there!", msg.getContent());
        assertEquals(userA, msg.getSenderId());
        assertEquals(1, thread.getMessages().size());
    }

    @Test
    void sendMessageFailsForUnregisteredThread() {
        MessagingService service = new MessagingService();
        UUID threadId = UUID.randomUUID();
        UUID senderId = UUID.randomUUID();

        assertThrows(NoSuchElementException.class, () ->
                service.sendMessage(threadId, senderId, "Missing thread"));
    }

    @Test
    void sendMessageRejectsNullThreadId() {
        MessagingService service = new MessagingService();
        UUID userA = UUID.randomUUID();
        assertThrows(IllegalArgumentException.class, () ->
                service.sendMessage(null, userA, "No threadId"));
    }

    @Test
    void sendMessageRejectsNullSenderId() {
        MessagingService service = new MessagingService();
        UUID userA = UUID.randomUUID();
        UUID userB = UUID.randomUUID();
        ChatThread thread = new ChatThread(UUID.randomUUID(), Set.of(userA, userB));
        service.registerThread(thread);

        assertThrows(IllegalArgumentException.class, () ->
                service.sendMessage(thread.getThreadId(), null, "No senderId"));
    }

    @Test
    void registerThreadRejectsNullThread() {
        MessagingService service = new MessagingService();
        assertThrows(IllegalArgumentException.class, () -> service.registerThread(null));
    }

    @Test
    void getThreadReturnsExpectedThread() {
        MessagingService service = new MessagingService();
        UUID userA = UUID.randomUUID();
        UUID userB = UUID.randomUUID();
        ChatThread thread = new ChatThread(UUID.randomUUID(), Set.of(userA, userB));
        service.registerThread(thread);

        Optional<ChatThread> found = service.getThread(thread.getThreadId());
        assertTrue(found.isPresent());
        assertEquals(thread, found.get());
    }
}
