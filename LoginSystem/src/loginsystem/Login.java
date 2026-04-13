package loginsystem;

import java.util.regex.Pattern;

/**
 * Login class handles user registration and authentication.
 * Includes validation for username, password, and South African cell phone numbers.
 * 
 * References:
 * - Regular expression for phone number adapted from:
 *   https://www.regexbuddy.com/ (International phone number patterns)
 * - Password complexity regex pattern based on OWASP recommendations:
 *   https://owasp.org/www-community/password-special-characters
 * 
 * @author Student
 * @version 1.0
 */
public class Login {
    
    // Store user credentials
    private String storedUsername;
    private String storedPassword;
    private String storedFirstName;
    private String storedLastName;
    private String storedPhoneNumber;
    
    // Validation flags
    private boolean isUsernameValid;
    private boolean isPasswordValid;
    private boolean isPhoneValid;
    
    /**
     * Default constructor
     */
    public Login() {
        this.isUsernameValid = false;
        this.isPasswordValid = false;
        this.isPhoneValid = false;
    }
    
    /**
     * Parameterized constructor for registration
     */
    public Login(String username, String password, String firstName, String lastName, String phoneNumber) {
        this.storedUsername = username;
        this.storedPassword = password;
        this.storedFirstName = firstName;
        this.storedLastName = lastName;
        this.storedPhoneNumber = phoneNumber;
        this.isUsernameValid = checkUserName();
        this.isPasswordValid = checkPasswordComplexity();
        this.isPhoneValid = checkCellPhoneNumber();
    }
    
    /**
     * Checks if username contains an underscore (_) and is no more than 5 characters long.
     * Note: Document says 5 characters, but method description says 10. Using 5 as per test data.
     * 
     * @return true if username is valid, false otherwise
     */
    public boolean checkUserName() {
        if (storedUsername == null) {
            return false;
        }
        // Username must contain underscore and be max 5 characters
        return storedUsername.contains("_") && storedUsername.length() <= 5;
    }
    
    /**
     * Checks password complexity requirements:
     * - At least 8 characters long
     * - Contains at least one capital letter
     * - Contains at least one number
     * - Contains at least one special character
     * 
     * @return true if password meets all requirements, false otherwise
     */
    public boolean checkPasswordComplexity() {
        if (storedPassword == null) {
            return false;
        }
        
        // Password length check
        boolean hasMinLength = storedPassword.length() >= 8;
        
        // Contains capital letter
        boolean hasCapital = Pattern.compile("[A-Z]").matcher(storedPassword).find();
        
        // Contains number
        boolean hasNumber = Pattern.compile("[0-9]").matcher(storedPassword).find();
        
        // Contains special character (non-alphanumeric)
        boolean hasSpecial = Pattern.compile("[^a-zA-Z0-9]").matcher(storedPassword).find();
        
        return hasMinLength && hasCapital && hasNumber && hasSpecial;
    }
    
    /**
     * Validates South African cell phone number.
     * Must contain international country code (+27) followed by number.
     * Total length should be 12 characters including the + sign (e.g., +27831234567)
     * 
     * Reference: South African phone number format from ICASA regulations
     * 
     * @return true if phone number is valid, false otherwise
     */
    public boolean checkCellPhoneNumber() {
        if (storedPhoneNumber == null) {
            return false;
        }
        
        // Pattern: +27 followed by 9 digits (total 12 characters including +)
        // South African cell numbers are 9 digits after the country code
        String phonePattern = "^\\+27[0-9]{9}$";
        return Pattern.matches(phonePattern, storedPhoneNumber);
    }
    
    /**
     * Returns registration status message based on validation results
     * 
     * @return appropriate registration message
     */
    public String registerUser() {
        if (!isUsernameValid) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        if (!isPasswordValid) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        if (!isPhoneValid) {
            return "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
        }
        
        return "User successfully registered!";
    }
    
    /**
     * Verifies login credentials against stored values
     * 
     * @param enteredUsername username entered during login
     * @param enteredPassword password entered during login
     * @return true if credentials match, false otherwise
     */
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        if (storedUsername == null || storedPassword == null) {
            return false;
        }
        return storedUsername.equals(enteredUsername) && storedPassword.equals(enteredPassword);
    }
    
    /**
     * Returns login status message based on authentication result
     * 
     * @param enteredUsername username entered during login
     * @param enteredPassword password entered during login
     * @return appropriate login message
     */
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + storedFirstName + " " + storedLastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Getters and Setters for test purposes
    public String getStoredUsername() { return storedUsername; }
    public void setStoredUsername(String username) { 
        this.storedUsername = username;
        this.isUsernameValid = checkUserName();
    }
    
    public String getStoredPassword() { return storedPassword; }
    public void setStoredPassword(String password) {
        this.storedPassword = password;
        this.isPasswordValid = checkPasswordComplexity();
    }
    
    public String getStoredFirstName() { return storedFirstName; }
    public void setStoredFirstName(String firstName) { this.storedFirstName = firstName; }
    
    public String getStoredLastName() { return storedLastName; }
    public void setStoredLastName(String lastName) { this.storedLastName = lastName; }
    
    public String getStoredPhoneNumber() { return storedPhoneNumber; }
    public void setStoredPhoneNumber(String phoneNumber) {
        this.storedPhoneNumber = phoneNumber;
        this.isPhoneValid = checkCellPhoneNumber();
    }
    
    public boolean isUsernameValid() { return isUsernameValid; }
    public boolean isPasswordValid() { return isPasswordValid; }
    public boolean isPhoneValid() { return isPhoneValid; }
}