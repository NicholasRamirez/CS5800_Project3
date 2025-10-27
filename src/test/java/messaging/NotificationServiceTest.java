package messaging;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class NotificationServiceTest {

    @Test
    void notifyNewMatchAddsNotification() {
        NotificationService service = new NotificationService();
        UUID user = UUID.randomUUID();
        UUID match = UUID.randomUUID();

        service.notifyNewMatch(user, match);
        var notes = service.getNotifications(user);

        assertEquals(1, notes.size());
        assertTrue(notes.get(0).contains("New_Match"));
    }

    @Test
    void notifyMessageAddsNotification() {
        NotificationService service = new NotificationService();
        UUID user = UUID.randomUUID();
        UUID thread = UUID.randomUUID();

        service.notifyMessage(user, thread);
        var notes = service.getNotifications(user);

        assertEquals(1, notes.size());
        assertTrue(notes.get(0).contains("New_Message"));
    }

    @Test
    void nullUserThrowsException() {
        NotificationService service = new NotificationService();
        assertThrows(IllegalArgumentException.class, () ->
                service.notifyNewMatch(null, UUID.randomUUID()));
    }
}
