/**
 * Login class handling user registration and authentication.
 * Validates username, password complexity, and South African cell phone numbers.
 */
public class Login {

    private final String firstName;
    private final String lastName;
    private final String username;
    private final String password;
    private final String cellPhoneNumber;

    public Login(String firstName, String lastName, String username, String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    /**
     * Checks that the username contains an underscore and is no more than five characters long.
     */
    public boolean checkUserName() {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    /**
     * Checks that the password is at least 8 characters, contains an uppercase letter,
     * a digit, and a special character.
     */
    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) {
            return false;
        }
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    /**
     * Validates a South African cell phone number with international dialling code.
     *
     * The number must start with +27 (South Africa's country code) followed by
     * exactly 9 subscriber digits, matching the SA National Numbering Plan format.
     *
     * Reference: Independent Communications Authority of South Africa (ICASA),
     * National Numbering Plan, 2016.
     * Regex pattern adapted from: https://regexr.com/39odc
     */
    public boolean checkCellPhoneNumber() {
        return cellPhoneNumber != null && cellPhoneNumber.matches("^\\+27[0-9]{9}$");
    }

    /**
     * Validates username and password and returns the appropriate registration message.
     * Cell phone validation is performed separately via checkCellPhoneNumber().
     */
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        return "Password successfully captured.";
    }

    /**
     * Verifies that the provided credentials match the stored registration details.
     */
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    /**
     * Returns a welcome message on successful login, or an error message on failure.
     */
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        }
        return "Username or password incorrect, please try again.";
    }
}
