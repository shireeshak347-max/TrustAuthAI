public class LoginAttempt {

    private String username;
    private String device;
    private int hour;
    private boolean passwordCorrect;
    private boolean otpCorrect;

    public LoginAttempt(
            String username,
            String device,
            int hour,
            boolean passwordCorrect,
            boolean otpCorrect) {

        this.username = username;
        this.device = device;
        this.hour = hour;
        this.passwordCorrect = passwordCorrect;
        this.otpCorrect = otpCorrect;
    }

    public String getUsername() {
        return username;
    }

    public String getDevice() {
        return device;
    }

    public int getHour() {
        return hour;
    }

    public boolean isPasswordCorrect() {
        return passwordCorrect;
    }

    public boolean isOtpCorrect() {
        return otpCorrect;
    }
}