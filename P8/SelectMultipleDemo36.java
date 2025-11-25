package practical;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class SelectMultipleDemo36 {
    public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
        
        WebDriver driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("C:\\My Folder\\FAMT\\MCA Semester 3\\Sample\\Selectable.html");
        
        WebElement tile1 = driver.findElement(By.xpath("//li[normalize-space()='1']"));
        WebElement tile5 = driver.findElement(By.xpath("//li[normalize-space()='5']"));
        WebElement tile11 = driver.findElement(By.xpath("//li[normalize-space()='11']"));
        
        Actions actions = new Actions(driver);
        
        actions.keyDown(Keys.CONTROL)
               .click(tile1)
               .click(tile5)
               .click(tile11)
               .keyUp(Keys.CONTROL)
               .build()
               .perform();
               
        System.out.println("Selected Tile 1, Tile 5, and Tile 11.");
        
        //driver.quit();
    }
}