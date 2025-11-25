package practical;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.google.common.io.Files;

public class TakeScreenshotDemo36 {
    public static void main(String[] args) throws IOException {
        System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
        
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();
        
        driver.get("http://demo.guru99.com/test/newtours/index.php");
        
        TakesScreenshot scrShot = ((TakesScreenshot) driver);
        
        File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
        
        File destFile = new File("newtours_screenshot.png");
        
        Files.copy(srcFile, destFile);
        
        System.out.println("Screenshot saved to: " + destFile.getAbsolutePath());
        
        driver.quit();
    }
}