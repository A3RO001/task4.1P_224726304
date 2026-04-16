package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests functions in LoginForm.
 * @author Anay Jayakumar
 */
public class LoginFormTest {

    // Basic identity checks (optional but okay)
    @Test
    public void testStudentIdentity() {
        String studentId = "224726304";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Anay Jayakumar";
        Assert.assertNotNull("Student name is null", studentName);
    }

    // -------- LOGIN TESTS --------

    @Test
    public void testEmptyUsernameAndPassword() {
        LoginStatus status = LoginForm.login(null, null);
        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Username", status.getMessage());
    }

    @Test
    public void testEmptyUsername() {
        LoginStatus status = LoginForm.login(null, "Anayj1308");
        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Username", status.getMessage());
    }

    @Test
    public void testEmptyPassword() {
        LoginStatus status = LoginForm.login("Anay", null);
        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Password", status.getMessage());
    }

    @Test
    public void testWrongUsername() {
        LoginStatus status = LoginForm.login("Wrong", "Anayj1308");
        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Credential mismatch", status.getMessage());
    }

    @Test
    public void testWrongPassword() {
        LoginStatus status = LoginForm.login("Anay", "wrong");
        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Credential mismatch", status.getMessage());
    }

    @Test
    public void testSuccessfulLogin() {
        LoginStatus status = LoginForm.login("Anay", "Anayj1308");
        Assert.assertTrue(status.isLoginSuccess());
        Assert.assertEquals("qwerty", status.getMessage());
    }


    @Test
    public void testValidateCorrectCode() {
        Assert.assertTrue(LoginForm.validateCode("qwerty"));
    }

    @Test
    public void testValidateWrongCode() {
        Assert.assertFalse(LoginForm.validateCode("wrong"));
    }

    @Test
    public void testValidateEmptyCode() {
        Assert.assertFalse(LoginForm.validateCode(null));
    }
}