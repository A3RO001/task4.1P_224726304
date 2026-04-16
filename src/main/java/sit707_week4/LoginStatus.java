package sit707_week4;

public class LoginStatus {

    private boolean loginSuccess;
    private String errorMsg;

    public LoginStatus(boolean success, String message) {
        this.loginSuccess = success;
        this.errorMsg = message;
    }

    public boolean isLoginSuccess() {
        return loginSuccess;
    }

    public String getMessage() {
        return errorMsg;
    }
}