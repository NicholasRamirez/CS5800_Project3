package authentication;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import user.Session;
import user.User;
import java.time.Instant;
import java.util.UUID;

public class VisitorTest {

    static class FakeAuthentication implements AuthenticationService {
        String fakeEmail;
        String fakePassword;
        boolean validateResult = true;
        boolean sendCalled = false;

        // opt-in exception simulation
        RuntimeException collectThrows;
        RuntimeException validateThrows;
        RuntimeException sendThrows;

        @Override
        public void collectCredentials(String email, String password) {
            // Simulate failure if needed
            if (collectThrows != null) throw collectThrows;
            this.fakeEmail = email;
            this.fakePassword = password;
        }

        @Override
        public void sendVerificationToken(String email) {
            // Simulate failure if needed
            if (sendThrows != null) throw sendThrows;
            sendCalled = true;
        }

        @Override
        public boolean validateCredentials(String email, String password) {
            // Simulate failure if needed
            if (validateThrows != null) throw validateThrows;
            return validateResult;
        }

        @Override
        public User createUser(String email, String passwordHash) {
            return new User(UUID.randomUUID(), email, "PENDING");
        }

        @Override
        public Session startSession(UUID userId) {
            return new Session(UUID.randomUUID(), Instant.now(), Instant.now().plusSeconds(600));
        }
    }

    @Test
    void provideCredentialsPassesEmailAndPassword() {
        FakeAuthentication auth = new FakeAuthentication();
        Visitor visitor = new Visitor(auth);

        visitor.provideCredentials("hello@gmail.com", "password");

        assertEquals("hello@gmail.com", auth.fakeEmail);
        assertEquals("password", auth.fakePassword);
    }

    @Test
    void provideCredentialsThrowsIfCollectFails() {
        FakeAuthentication auth = new FakeAuthentication();
        auth.collectThrows = new IllegalArgumentException("Invalid email");
        Visitor visitor = new Visitor(auth);

        assertThrows(IllegalArgumentException.class, () ->
                visitor.provideCredentials("Bad email", "password"));
    }

    @Test
    void provideCredentialsThrowsIfValidateFails() {
        FakeAuthentication auth = new FakeAuthentication();
        auth.validateThrows = new IllegalArgumentException("Invalid credentials");
        Visitor visitor = new Visitor(auth);

        assertThrows(IllegalArgumentException.class, () ->
                visitor.provideCredentials("hello@gmail.com", "uhhh"));
    }

    @Test
    void verifyTokenSendsVerificationToEmail() {
        FakeAuthentication auth = new FakeAuthentication();
        Visitor visitor = new Visitor(auth);

        visitor.provideCredentials("hello@gmail.com", "password");
        visitor.verifyToken("ABC123");

        assertTrue(auth.sendCalled);
    }

    @Test
    void verifyTokenThrowsIfSendFails() {
        FakeAuthentication auth = new FakeAuthentication();
        auth.sendThrows = new IllegalArgumentException("Rate limit");
        Visitor visitor = new Visitor(auth);

        visitor.provideCredentials("hello@gmail.com", "password");
        assertThrows(IllegalArgumentException.class, () ->
                visitor.verifyToken("ABC123"));
    }
}
