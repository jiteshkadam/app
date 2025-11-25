package practical;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathLocatorDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Roll No: 28, Name: Pramod Gurav");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        
        driver.get("https://demo.guru99.com/test/selenium-xpath.html");
        WebElement userId = driver.findElement(By.xpath("/html/body/form/table/tbody/tr[1]/td[2]/input"));
        WebElement password = driver.findElement(By.xpath("/html/body/form/table/tbody/tr[2]/td[2]/input"));
        WebElement btn = driver.findElement(By.xpath("/html/body/form/table/tbody/tr[3]/td[2]/input[1]"));
        
        userId.sendKeys("pramod");
        password.sendKeys("12345");
        Thread.sleep(2000);
        btn.click();

        Thread.sleep(2000);
        driver.switchTo().alert().accept();
    }
}