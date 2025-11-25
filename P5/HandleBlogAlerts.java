package practical;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBlogAlerts {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Roll no 36, Name Jitesh Sandesh Kadam");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://only-testing-blog.blogspot.com/2013/09/test.html");
        WebElement button1 = driver.findElement(By.xpath("//*[@id=\"post-body-6522850981930750493\"]/div[1]/button"));
        button1.click();
        Alert alert1 = driver.switchTo().alert();
        System.out.println("Msg: " + alert1.getText());
        Thread.sleep(2000);
        alert1.accept();
        System.out.println("Ok click");
        button1.click();
        Alert alert2 = driver.switchTo().alert();
        Thread.sleep(2000);
        alert2.dismiss();
        System.out.println("Cancel click");
        WebElement button2 = driver.findElement(By.xpath("//*[@id=\"post-body-6522850981930750493\"]/div[1]/input"));
        button2.click();
        Alert alert3 = driver.switchTo().alert();
        System.out.println("Msg: " + alert3.getText());
        Thread.sleep(2000);
        alert3.accept();
        driver.quit();
    }
}