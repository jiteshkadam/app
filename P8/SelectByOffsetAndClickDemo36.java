package practical;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class SelectByOffsetAndClickDemo36 {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.gecko.driver", "C:\\Selenium_setup\\Selenium_setup\\geckodriver.exe");
        
        WebDriver driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("C:\\My Folder\\FAMT\\MCA Semester 3\\Sample\\Selectable.html");
        
        Actions actions = new Actions(driver);
        
        WebElement listContainer = driver.findElement(By.id("selectable"));
        
        actions.moveToElement(listContainer).moveByOffset(250, 40).click().build().perform();
        System.out.println("Selected Tile 3 using moveByOffset.");
        
        Thread.sleep(1000);

        WebElement tile11 = driver.findElement(By.xpath("//li[normalize-space()='11']"));
        tile11.click();
        System.out.println("Selected Tile 11 using a standard click.");
        
        //driver.quit();
    }
}