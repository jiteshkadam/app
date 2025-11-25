package practical;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssLocatorsPracticeForm {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Roll No: 28, Name: Pramod Gurav");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/automation-practice-form");
        driver.manage().window().maximize();
        WebElement firstName = driver.findElement(By.cssSelector("#firstName"));
        WebElement lastName = driver.findElement(By.cssSelector("#lastName"));
        WebElement email = driver.findElement(By.cssSelector("input[placeholder='name@example.com']"));
        WebElement male = driver.findElement(By.cssSelector("label[for='gender-radio-1']"));
        WebElement mobile = driver.findElement(By.cssSelector("input[placeholder='Mobile Number']"));
        firstName.sendKeys("Jitesh");
        lastName.sendKeys("Kadam");
        email.sendKeys("pramod@gmail.com");
        male.click();
        mobile.sendKeys("9876543210");
        Thread.sleep(3000);
    }
}