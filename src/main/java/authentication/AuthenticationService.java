package authentication;

import java.util.UUID;
import user.User;
import user.Session;

public interface AuthenticationService {

    void collectCredentials(String email, String password);

    void sendVerificationToken(String email);

    boolean validateCredentials(String email, String password);

    User createUser(String email, String passwordHash);

    Session startSession(UUID userId);

}