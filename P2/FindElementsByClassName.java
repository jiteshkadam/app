package practical;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsByClassName {
    public static void main(String[] args) {
        System.out.println("Roll No: 28, Name: Pramod Gurav");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("http://demo.guru99.com/test/facebook.html");
        List<WebElement> elements = driver.findElements(By.className("inputtext"));
        for (WebElement element : elements) {
            System.out.println(element.getAttribute("class"));
        }
        System.out.println("Total elements with class 'inputtext': " + elements.size());
    }
}