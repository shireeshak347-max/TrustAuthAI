public class RiskEngine {

    public int calculateRisk(LoginAttempt attempt, User user) {

        int risk = 0;

        // Password verification
        if (attempt.isPasswordCorrect()) {
            risk += 40;
        } else {
            risk += 40;
        }

        // OTP verification
        if (attempt.isOtpCorrect()) {
            risk += 30;
        } else {
            risk -= 20;
        }

        // Device verification
        if (attempt.getDevice().equals(user.getTrustedDevice())) {
            risk += 15;
        } else {
            risk -= 20;
        }

        // Normal login time
        if (attempt.getHour() >= 6 && attempt.getHour() <= 22) {
            risk += 10;
        } else {
            risk -= 15;
        }

        // Failed login history
        if (user.getFailedAttempts() >= 3) {
            risk -= 20;
        }

        // Keep score between 0 and 100
        if (risk < 0) {
            risk = 0;
        }

        if (risk > 100) {
            risk = 100;
        }

        return risk;
    }

    public String getRiskLevel(int risk) {

        if (risk >= 80) {
            return "CRITICAL";
        } else if (risk >= 60) {
            return "HIGH";
        } else if (risk >= 30) {
            return "MEDIUM";
        } else {
            return "LOW";
        }
    }
}