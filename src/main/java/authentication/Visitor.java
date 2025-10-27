package authentication;

public class Visitor {

    // Not in class diagram but added
    private AuthenticationService authService;

    private String email;
    private String password;
    private String token;

    // Not in class diagram but added
    public Visitor(AuthenticationService authService) {
        this.authService = authService;
    }

    // Method edited from class diagram
    public void provideCredentials(String email, String password) {
        this.email = email;
        this.password = password;

        authService.collectCredentials(email, password);
        boolean isValid = authService.validateCredentials(email, password);
    }

    // Method edited from class diagram
    public void verifyToken(String token) {
        this.token = token;
        authService.sendVerificationToken(email);
    }
}
