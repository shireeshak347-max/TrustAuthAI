import java.time.LocalDateTime;

public class AuditLogger {

    public void log(String username, String status, int risk) {

        System.out.println();
        System.out.println("========== SECURITY AUDIT ==========");
        System.out.println("Time     : " + LocalDateTime.now());
        System.out.println("User     : " + username);
        System.out.println("Status   : " + status);
        System.out.println("Risk     : " + risk + "%");
        System.out.println("====================================");
    }
}