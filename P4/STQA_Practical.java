package practical;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class STQA_Practical {
    public static void main(String[] args) {
        System.out.println("Roll no 28, Name Pramod Gurav");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/browser-windows");
        String parent = driver.getWindowHandle();
        driver.findElement(By.id("tabButton")).click();
        switchToChildAndPrint(driver, parent, By.id("sampleHeading"));
        driver.findElement(By.id("windowButton")).click();
        switchToChildAndPrint(driver, parent, By.id("sampleHeading"));
        driver.findElement(By.id("messageWindowButton")).click();
        switchToChildAndPrint(driver, parent, By.tagName("body"));
        driver.quit();
    }

    private static void switchToChildAndPrint(WebDriver driver, String parent, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        Set<String> handles = driver.getWindowHandles();
        for (String win : handles) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
                try {
                    WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
                    System.out.println(element.getText());
                } catch (Exception e) {
                    System.out.println("Could not locate element: " + locator);
                }
                driver.close();
            }
        }
        driver.switchTo().window(parent);
    }
}
