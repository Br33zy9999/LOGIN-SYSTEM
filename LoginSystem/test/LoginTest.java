import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Login class.
 * Tests cover username validation, password complexity,
 * phone number validation, and login functionality.
 */
public class LoginTest {
    
    private Login login;
    
    @BeforeEach
    void setUp() {
        login = new Login();
    }
    
    // ============ assertEquals Tests ============
    
    @Test
    void testUsernameCorrectlyFormatted_assertEquals() {
        // Test Data: "kyl_1"
        login.setStoredUsername("kyl_1");
        login.setStoredFirstName("Kyle");
        login.setStoredLastName("Smith");
        
        boolean isValid = login.checkUserName();
        assertTrue(isValid);
        
        // Simulate successful login to get welcome message
        login.setStoredPassword("Ch&sec@ke99l");
        String result = login.returnLoginStatus("kyl_1", "Ch&sec@ke99l");
        assertEquals("Welcome Kyle Smith, it is great to see you again.", result);
    }
    
    @Test
    void testUsernameIncorrectlyFormatted_assertEquals() {
        // Test Data: "kyle!!!!!!!"
        login.setStoredUsername("kyle!!!!!!!");
        
        String result = login.registerUser();
        assertEquals("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.", 
                     result);
    }
    
    @Test
    void testPasswordMeetsComplexity_assertEquals() {
        // Test Data: "Ch&sec@ke99l"
        login.setStoredUsername("kyl_1");
        login.setStoredPassword("Ch&sec@ke99l");
        
        boolean isValid = login.checkPasswordComplexity();
        assertTrue(isValid);
        
        String result = login.registerUser();
        assertEquals("User successfully registered!", result);
    }
    
    @Test
    void testPasswordDoesNotMeetComplexity_assertEquals() {
        // Test Data: "password"
        login.setStoredUsername("kyl_1");
        login.setStoredPassword("password");
        
        String result = login.registerUser();
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.", 
                     result);
    }
    
    @Test
    void testCellPhoneCorrectlyFormatted_assertEquals() {
        // Test Data: +27838968976
        login.setStoredUsername("kyl_1");
        login.setStoredPassword("Ch&sec@ke99l");
        login.setStoredPhoneNumber("+27838968976");
        
        String result = login.registerUser();
        assertEquals("User successfully registered!", result);
    }
    
    @Test
    void testCellPhoneIncorrectlyFormatted_assertEquals() {
        // Test Data: 08966553
        login.setStoredUsername("kyl_1");
        login.setStoredPassword("Ch&sec@ke99l");
        login.setStoredPhoneNumber("08966553");
        
        String result = login.registerUser();
        assertEquals("Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.", 
                     result);
    }
    
    // ============ assertTrue/False Tests ============
    
    @Test
    void testLoginSuccessful_assertTrue() {
        login = new Login("john_doe", "Pass@1234", "John", "Doe", "+27721234567");
        
        boolean result = login.loginUser("john_doe", "Pass@1234");
        assertTrue(result);
    }
    
    @Test
    void testLoginFailed_assertFalse() {
        login = new Login("john_doe", "Pass@1234", "John", "Doe", "+27721234567");
        
        boolean result = login.loginUser("john_doe", "wrongpass");
        assertFalse(result);
    }
    
    @Test
    void testUsernameCorrectlyFormatted_assertTrue() {
        login.setStoredUsername("kyl_1");
        boolean result = login.checkUserName();
        assertTrue(result);
    }
    
    @Test
    void testUsernameIncorrectlyFormatted_assertFalse() {
        login.setStoredUsername("kyle!!!!!!!");
        boolean result = login.checkUserName();
        assertFalse(result);
    }
    
    @Test
    void testPasswordMeetsComplexity_assertTrue() {
        login.setStoredPassword("Ch&sec@ke99l");
        boolean result = login.checkPasswordComplexity();
        assertTrue(result);
    }
    
    @Test
    void testPasswordDoesNotMeetComplexity_assertFalse() {
        login.setStoredPassword("password");
        boolean result = login.checkPasswordComplexity();
        assertFalse(result);
    }
    
    @Test
    void testCellPhoneNumberCorrectlyFormatted_assertTrue() {
        login.setStoredPhoneNumber("+27838968976");
        boolean result = login.checkCellPhoneNumber();
        assertTrue(result);
    }
    
    @Test
    void testCellPhoneNumberIncorrectlyFormatted_assertFalse() {
        login.setStoredPhoneNumber("08966553");
        boolean result = login.checkCellPhoneNumber();
        assertFalse(result);
    }
}