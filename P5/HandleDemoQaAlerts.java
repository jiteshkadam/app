package practical;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HandleDemoQaAlerts {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Roll no 28, Name Pramod Gurav");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/alerts");
        driver.findElement(By.id("alertButton")).click();
        Alert alert1 = driver.switchTo().alert();
        System.out.println("Msg: " + alert1.getText());
        Thread.sleep(2000);
        alert1.accept();
        driver.findElement(By.id("timerAlertButton")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert2 = driver.switchTo().alert();
        System.out.println("Alert2: " + alert2.getText());
        alert2.accept();
        System.out.println("Second alert accepted");
        driver.findElement(By.id("confirmButton")).click();
        Alert alert3 = driver.switchTo().alert();
        System.out.println("Msg: " + alert3.getText());
        Thread.sleep(2000);
        alert3.dismiss(); // Clicking "Cancel"
        System.out.println("Confirm alert handled");
        driver.findElement(By.id("promptButton")).click();
        Alert promptAlert = driver.switchTo().alert();
        System.out.println("Prompt Message: " + promptAlert.getText());
        promptAlert.sendKeys("Vaibhav");
        Thread.sleep(2000);
        promptAlert.accept();
        System.out.println("Prompt alert accepted with input.");
        driver.quit();
    }
}