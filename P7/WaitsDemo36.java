package practical;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsDemo36 {
    public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
        
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://demoqa.com/alerts");
        
        driver.findElement(By.id("alertButton")).click();
        Alert alert1 = driver.switchTo().alert();
        alert1.accept();
        System.out.println("Handled the first alert using implicit wait.");
        
        driver.findElement(By.id("timerAlertButton")).click();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.alertIsPresent());
        
        Alert alert2 = driver.switchTo().alert();
        System.out.println("Delayed alert text: " + alert2.getText());
        alert2.accept();
        System.out.println("Handled the second alert using explicit wait.");
        
        //driver.quit();
    }
}