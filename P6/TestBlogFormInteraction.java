package practical;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class TestBlogFormInteraction {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("http://only-testing-blog.blogspot.com/2013/09/test.html");
        driver.manage().window().maximize();
        WebElement firstName = driver.findElement(By.name("fname"));
        if (firstName.isEnabled()) {
            firstName.sendKeys("Rushali");
            System.out.println("First name entered: Rushali");
        } else {
            System.out.println("First name textbox is disabled.");
        }
        WebElement lastName = driver.findElement(By.name("lname"));
        if (lastName.isEnabled()) {
            lastName.sendKeys("Chavan");
            System.out.println("Last name entered: Chavan");
        } else {
            System.out.println("Last name textbox is disabled.");
        }
        WebElement bikeCheck = driver.findElement(By.xpath("//input[@value='Bike']"));
        WebElement carCheck = driver.findElement(By.xpath("//input[@value='Car']"));
        bikeCheck.click();
        carCheck.click();
        System.out.println("Selected: I have a bike, I have a car");
        WebElement maleRadio = driver.findElement(By.xpath("//input[@value='male']"));
        maleRadio.click();
        System.out.println("Selected gender: Male");
        Thread.sleep(2000);
        driver.switchTo().frame("frame1");
        WebElement carDropDown = driver.findElement(By.id("Carlist"));
        Select carList = new Select(carDropDown);
        if (carList.isMultiple()) {
            System.out.println("Car dropdown is Multi-Select.");
        } else {
            System.out.println("Car dropdown is Single-Select.");
        }
        carList.selectByVisibleText("Opel");
        System.out.println("Selected Car Model: Opel");
        WebElement countryDropDown = driver.findElement(By.name("FromLB"));
        Select countryList = new Select(countryDropDown);
        if (countryList.isMultiple()) {
            System.out.println("Countries list is Multi-Select.");
            countryList.selectByVisibleText("India");
            countryList.selectByVisibleText("USA");
            countryList.selectByVisibleText("Germany");
            
            System.out.println("Selected countries are:");
            List<WebElement> selectedCountries = countryList.getAllSelectedOptions();
            for (WebElement option : selectedCountries) {
                System.out.println("- " + option.getText());
            }
        } else {
            System.out.println("Countries list is Single-Select.");
        }
        driver.switchTo().defaultContent();
        Thread.sleep(3000);
        driver.quit();
    }
}