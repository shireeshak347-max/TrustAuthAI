import java.util.UUID;

public class SessionManager {

    private String sessionId;

    public void createSession(String username) {

        sessionId = UUID.randomUUID().toString();

        System.out.println();
        System.out.println("========== SESSION ==========");
        System.out.println("User       : " + username);
        System.out.println("Session ID : " + sessionId);
        System.out.println("Status     : ACTIVE");
        System.out.println("=============================");
    }

    public void logout() {

        if (sessionId != null) {

            System.out.println();
            System.out.println("Session destroyed successfully.");

            sessionId = null;

        } else {

            System.out.println("No active session.");
        }
    }
}