import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {

    private static final String FIRST_NAME   = "John";
    private static final String LAST_NAME    = "Doe";
    private static final String VALID_USER   = "kyl_1";
    private static final String VALID_PASS   = "Ch&&sec@ke99!";
    private static final String VALID_CELL   = "+27838968976";

    // =========================================================================
    // assertEquals tests
    // =========================================================================

    /** Username correctly formatted ("kyl_1") — expects welcome message on login. */
    @Test
    public void testUsernameCorrectlyFormatted_assertEquals() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, VALID_PASS, VALID_CELL);
        assertEquals(
            "Welcome John, Doe it is great to see you again.",
            login.returnLoginStatus(VALID_USER, VALID_PASS)
        );
    }

    /** Username incorrectly formatted ("kyle!!!!!!!") — expects username error. */
    @Test
    public void testUsernameIncorrectlyFormatted_assertEquals() {
        Login login = new Login(FIRST_NAME, LAST_NAME, "kyle!!!!!!!", VALID_PASS, VALID_CELL);
        assertEquals(
            "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.",
            login.registerUser()
        );
    }

    /** Password meets complexity ("Ch&&sec@ke99!") — expects password success message. */
    @Test
    public void testPasswordMeetsComplexity_assertEquals() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, VALID_PASS, VALID_CELL);
        assertEquals("Password successfully captured.", login.registerUser());
    }

    /** Password does not meet complexity ("password") — expects password error. */
    @Test
    public void testPasswordDoesNotMeetComplexity_assertEquals() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, "password", VALID_CELL);
        assertEquals(
            "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.",
            login.registerUser()
        );
    }

    /** Cell phone correctly formatted ("+27838968976") — expects cell success message. */
    @Test
    public void testCellPhoneCorrectlyFormatted_assertEquals() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, VALID_PASS, "+27838968976");
        String result = login.checkCellPhoneNumber()
            ? "Cell number successfully captured."
            : "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
        assertEquals("Cell number successfully captured.", result);
    }

    /** Cell phone incorrectly formatted ("08966553") — expects cell error message. */
    @Test
    public void testCellPhoneIncorrectlyFormatted_assertEquals() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, VALID_PASS, "08966553");
        String result = login.checkCellPhoneNumber()
            ? "Cell number successfully captured."
            : "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
        assertEquals(
            "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.",
            result
        );
    }

    // =========================================================================
    // assertTrue / assertFalse tests
    // =========================================================================

    /** Successful login with correct credentials returns true. */
    @Test
    public void testLoginSuccessful_assertTrue() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, VALID_PASS, VALID_CELL);
        assertTrue(login.loginUser(VALID_USER, VALID_PASS));
    }

    /** Failed login with wrong credentials returns false. */
    @Test
    public void testLoginFailed_assertFalse() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, VALID_PASS, VALID_CELL);
        assertFalse(login.loginUser("wrongUser", "wrongPass"));
    }

    /** Username "kyl_1" is correctly formatted — returns true. */
    @Test
    public void testUsernameCorrectlyFormatted_assertTrue() {
        Login login = new Login(FIRST_NAME, LAST_NAME, "kyl_1", VALID_PASS, VALID_CELL);
        assertTrue(login.checkUserName());
    }

    /** Username "kyle!!!!!!!" is incorrectly formatted — returns false. */
    @Test
    public void testUsernameIncorrectlyFormatted_assertFalse() {
        Login login = new Login(FIRST_NAME, LAST_NAME, "kyle!!!!!!!", VALID_PASS, VALID_CELL);
        assertFalse(login.checkUserName());
    }

    /** Password "Ch&&sec@ke99!" meets complexity requirements — returns true. */
    @Test
    public void testPasswordMeetsComplexity_assertTrue() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, "Ch&&sec@ke99!", VALID_CELL);
        assertTrue(login.checkPasswordComplexity());
    }

    /** Password "password" does not meet complexity requirements — returns false. */
    @Test
    public void testPasswordDoesNotMeetComplexity_assertFalse() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, "password", VALID_CELL);
        assertFalse(login.checkPasswordComplexity());
    }

    /** Cell phone "+27838968976" is correctly formatted — returns true. */
    @Test
    public void testCellPhoneCorrectlyFormatted_assertTrue() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, VALID_PASS, "+27838968976");
        assertTrue(login.checkCellPhoneNumber());
    }

    /** Cell phone "08966553" is incorrectly formatted — returns false. */
    @Test
    public void testCellPhoneIncorrectlyFormatted_assertFalse() {
        Login login = new Login(FIRST_NAME, LAST_NAME, VALID_USER, VALID_PASS, "08966553");
        assertFalse(login.checkCellPhoneNumber());
    }
}
