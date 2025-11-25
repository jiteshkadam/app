package practical10;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest36 {
    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return new Object[][] {
            { "validuser", "validpass", "Success" },
            { "validuser", "invalidpass", "Failure" },
            { "invaliduser", "validpass", "Failure" },
            { "invaliduser", "invalidpass", "Failure" }
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, String expectedResult) {
        System.out.println("Testing with Username: " + username + ", Password: " + password);
        String actualResult;

        if (username.equals("validuser") && password.equals("validpass")) {
            actualResult = "Success";
            System.out.println("Login Successful Message Displayed");
        } else {
            actualResult = "Failure";
            System.out.println("Error Message Displayed: Invalid Credentials");
        }
        
        Assert.assertEquals(actualResult, expectedResult);
    }
}