public class User {

    private String username;
    private String password;
    private String trustedDevice;
    private int failedAttempts;

    public User(String username, String password, String trustedDevice) {
        this.username = username;
        this.password = password;
        this.trustedDevice = trustedDevice;
        this.failedAttempts = 0;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getTrustedDevice() {
        return trustedDevice;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void increaseFailedAttempts() {
        failedAttempts++;
    }

    public void resetFailedAttempts() {
        failedAttempts = 0;
    }
}