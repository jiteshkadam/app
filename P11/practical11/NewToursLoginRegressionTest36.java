package practical11;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewToursLoginRegressionTest36 {
    public WebDriver driver;

    @BeforeTest
    public void setup() {
        System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/test/newtours/");
    }

    @Test
    public void testSuccessfulLogin() {
        driver.findElement(By.name("userName")).sendKeys("test");
        driver.findElement(By.name("password")).sendKeys("test");
        driver.findElement(By.name("submit")).click();
        
        String expectedTitle = "Login: Mercury Tours";
        String actualTitle = driver.getTitle();
        
        Assert.assertEquals(actualTitle, expectedTitle, "Login was not successful!");
        System.out.println("Regression Test Passed: Login is working as expected.");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            //driver.quit();
        }
    }
}