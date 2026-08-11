import java.util.ArrayList;
import java.util.Scanner;

public class AuthService {

    private ArrayList<User> users = new ArrayList<>();

    private OTPService otpService = new OTPService();
    private RiskEngine riskEngine = new RiskEngine();
    private AuditLogger auditLogger = new AuditLogger();
    private SessionManager sessionManager = new SessionManager();

    public void register(Scanner scanner) {

        System.out.println();
        System.out.println("========== USER REGISTRATION ==========");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter trusted device name: ");
        String device = scanner.nextLine();

        User user = new User(username, password, device);

        users.add(user);

        System.out.println();
        System.out.println("User registered successfully! ✅");
    }

    public void login(Scanner scanner) {

        System.out.println();
        System.out.println("========== USER LOGIN ==========");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        User user = findUser(username);

        if (user == null) {

            System.out.println("User not found.");

            auditLogger.log(username, "USER NOT FOUND", 0);

            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        boolean passwordCorrect =
                user.getPassword().equals(password);

        System.out.print("Enter device name: ");
        String device = scanner.nextLine();

        System.out.print("Enter login hour (0-23): ");
        int hour = Integer.parseInt(scanner.nextLine());

        String generatedOTP = otpService.generateOTP();

        System.out.println();
        System.out.println("Your OTP is: " + generatedOTP);

        System.out.print("Enter OTP: ");
        String enteredOTP = scanner.nextLine();

        boolean otpCorrect =
                otpService.verifyOTP(generatedOTP, enteredOTP);

        LoginAttempt attempt = new LoginAttempt(
                username,
                device,
                hour,
                passwordCorrect,
                otpCorrect
        );

        int risk = riskEngine.calculateRisk(attempt, user);

        String riskLevel = riskEngine.getRiskLevel(risk);

        System.out.println();
        System.out.println("========== AUTHENTICATION RESULT ==========");
        System.out.println("Password : " +
                (passwordCorrect ? "CORRECT" : "INCORRECT"));

        System.out.println("OTP      : " +
                (otpCorrect ? "CORRECT" : "INCORRECT"));

        System.out.println("Device   : " +
                (device.equals(user.getTrustedDevice())
                        ? "TRUSTED"
                        : "UNKNOWN"));

        System.out.println("Risk     : " + risk + "%");
        System.out.println("Level    : " + riskLevel);

        if (passwordCorrect && otpCorrect && risk >= 60) {

            user.resetFailedAttempts();

            System.out.println();
            System.out.println("✅ ACCESS GRANTED");

            auditLogger.log(
                    username,
                    "LOGIN SUCCESS",
                    risk
            );

            sessionManager.createSession(username);

        } else {

            user.increaseFailedAttempts();

            System.out.println();
            System.out.println("❌ ACCESS DENIED");

            auditLogger.log(
                    username,
                    "LOGIN BLOCKED",
                    risk
            );
        }
    }

    private User findUser(String username) {

        for (User user : users) {

            if (user.getUsername().equals(username)) {
                return user;
            }
        }

        return null;
    }

    public void logout() {

        sessionManager.logout();
    }
}