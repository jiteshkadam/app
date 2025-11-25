package practical;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class STQA_Program {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Roll No 28e, Name: Pramod Gurav");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        System.out.println("Browser and URL open successfully...");
        driver.get("https://www.google.com/");
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Page Title Length: " + driver.getTitle().length());
        String currentURL = driver.getCurrentUrl();
        String expectedURL = "https://www.google.com/";
        if (currentURL.contains(expectedURL)) {
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }
        String src = driver.getPageSource();
        System.out.println("Page Title Length: " + src.length());
        driver.quit();
        System.out.println("Browser close successfully...!");
    }
}