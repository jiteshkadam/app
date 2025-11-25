package practical;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SortableDemo36 {
    public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
        
        WebDriver driver = new FirefoxDriver();
        
        driver.get("C:\\My Folder\\FAMT\\MCA Semester 3\\Sample\\Sortable.html");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement sourceTile = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//li[normalize-space()='3']")));
        WebElement targetTile = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//li[normalize-space()='2']")));
        
        Actions actions = new Actions(driver);
        
        actions.dragAndDrop(sourceTile, targetTile).perform();
        
        System.out.println("Moved tile '3' to the position of tile '2'.");
        
        //driver.quit();
    }
}