package practical;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropDemo36 {
    public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
        
        WebDriver driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("http://demo.guru99.com/test/drag_drop.html");
        
        WebElement sourceElement = driver.findElement(By.xpath("//a[text()=' BANK ']"));
        
        WebElement targetElement = driver.findElement(By.xpath("//ol[@id='bank']/li"));
        
        Actions actions = new Actions(driver);
        
        actions.dragAndDrop(sourceElement, targetElement).perform();
        
        System.out.println("Drag and drop action performed successfully.");
    }
}