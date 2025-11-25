package practical;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleLocatorsDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Roll No: 28, Name: Pramod Gurav");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/newtours/");
        WebElement signOnLink = driver.findElement(By.linkText("SIGN-ON"));
        signOnLink.click();
        Thread.sleep(1000);
        WebElement registerLink = driver.findElement(By.partialLinkText("REG"));
        registerLink.click();
        Thread.sleep(1000);
        WebElement firstName = driver.findElement(By.name("firstName"));
        firstName.sendKeys("Pramod");
        WebElement emailId = driver.findElement(By.id("userName"));
        emailId.sendKeys("pramod.gurav@example.com");
        Thread.sleep(3000);
    }
}