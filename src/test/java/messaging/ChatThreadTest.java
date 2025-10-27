package messaging;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class ChatThreadTest {

    @Test
    void createChatThreadWithValidParticipants() {
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        ChatThread thread = new ChatThread(UUID.randomUUID(), Set.of(a, b));

        assertNotNull(thread.getThreadId());
        assertFalse(thread.isArchived());
        assertEquals(2, thread.getParticipants().size());
    }

    @Test
    void cannotCreateChatThreadWithNullParticipants() {
        assertThrows(IllegalArgumentException.class, () ->
                new ChatThread(UUID.randomUUID(), null));
    }

    @Test
    void addMessageSuccessfully() {
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        ChatThread thread = new ChatThread(UUID.randomUUID(), Set.of(a, b));
        Message msg = new Message(a, "Hi!");

        thread.addMessage(msg);
        assertEquals(1, thread.getMessages().size());
    }

    @Test
    void cannotAddMessageWhenArchived() {
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        ChatThread thread = new ChatThread(UUID.randomUUID(), Set.of(a, b));
        thread.archive();

        Message msg = new Message(a, "Hi!");
        assertThrows(IllegalStateException.class, () -> thread.addMessage(msg));
    }
}