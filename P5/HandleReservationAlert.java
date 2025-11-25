package practical;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleReservationAlert {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Roll no 16, Name Rushali Baliram Chavan");
        System.out.println("Prompt Text: Please enter number of passengers");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/jites/Downloads/Flight_Reservation/flight_reservation.html");
        WebElement button = driver.findElement(By.xpath("/html/body/div/div/div[2]/form/div[10]/input[1]"));
        button.click();
        Alert promptAlert = driver.switchTo().alert();
        System.out.println("Prompt Text: " + promptAlert.getText());
        promptAlert.sendKeys("Rushali Baliram Chavan");
        Thread.sleep(2000);
        promptAlert.accept();
        driver.quit();
    }
}