package practical;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class HandleIframe {
    public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "C:\\STQA Setup\\Selenium_setup\\geckodriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/jites/Downloads/Flight_Reservation/flight_reservation.html");
        System.out.println("Roll no 28, Name Pramod Gurav");
        driver.switchTo().frame(0);
        String h1Frame1 = driver.findElement(By.tagName("h1")).getText();
        System.out.println(h1Frame1);
        driver.switchTo().defaultContent();
        driver.switchTo().frame(1);
        String h1Frame2 = driver.findElement(By.tagName("h1")).getText();
        System.out.println(h1Frame2);
        WebElement childIframe = driver.findElement(By.tagName("iframe"));
        driver.switchTo().frame(childIframe);
        String h1Nested = driver.findElement(By.tagName("h1")).getText();
        System.out.println(h1Nested);
        driver.switchTo().parentFrame();
        driver.switchTo().defaultContent();
    }
}