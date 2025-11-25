package practical11;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GoogleTitleValidationTest36 {
    public WebDriver driver;

    @BeforeTest
    public void setup() {
        System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
        driver = new FirefoxDriver();
        driver.get("https://www.google.com");
    }

    @Test
    public void validatePageTitle() {
        String expectedTitle = "Google";
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle, "The page title does not match!");
        System.out.println("Validation Passed: The page title is '" + actualTitle + "'.");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            //driver.quit();
        }
    }
}