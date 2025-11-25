package practical10;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTest36 {
    public WebDriver driver;
    @BeforeTest
    @Parameters("browser")
    public void setup(String browser) {
        if (browser.equalsIgnoreCase("firefox")) {
            System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
            driver = new FirefoxDriver();
            System.out.println("Firefox Browser Launched");
        } else if (browser.equalsIgnoreCase("chrome")) {
            System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
            driver = new ChromeDriver();
            System.out.println("Chrome Browser Launched");
        }
    }
    @Test
    public void verifyTitle() {
        driver.get("https://www.google.com");
        String pageTitle = driver.getTitle();
        System.out.println("The page title is: " + pageTitle);
        Assert.assertEquals(pageTitle, "Google");
    }
    @AfterTest
    public void tearDown() {
        if (driver != null) {
            //driver.quit();
        }
    }
}