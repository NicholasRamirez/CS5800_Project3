package user;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

public class UserTest {

    @Test
    void receiveNotificationWithNoEmailShown() {
        var user = new User(UUID.randomUUID(), "hidden@gmail.com", "ACTIVE");
        assertDoesNotThrow(() -> user.receiveNotification("Hello"));
    }
}
