package practical;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DroppableDemo36 {
    public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
        
        WebDriver driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://demoqa.com/droppable/");
        
        WebElement source = driver.findElement(By.id("draggable"));
        
        WebElement target = driver.findElement(By.id("droppable"));
        
        Actions actions = new Actions(driver);
        
        actions.clickAndHold(source).moveToElement(target).release().perform();
        
        System.out.println("Dropped the element into the target box.");
    }
}