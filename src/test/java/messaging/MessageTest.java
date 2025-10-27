package messaging;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

public class MessageTest {

    @Test
    void messageIsCreatedWithValidFields() {
        UUID senderId = UUID.randomUUID();
        Message message = new Message(senderId, "Hello!");

        assertNotNull(message.getMessageId());
        assertEquals(senderId, message.getSenderId());
        assertEquals("Hello!", message.getContent());
        assertNotNull(message.getSentAt());
    }

    @Test
    void nullSenderThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                new Message(null, "Test"));
    }

    @Test
    void nullContentThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                new Message(UUID.randomUUID(), null));
    }
}
