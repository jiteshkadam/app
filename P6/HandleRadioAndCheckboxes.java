package practical;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleRadioAndCheckboxes {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Roll no 28, Name Pramod Gurav");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        
        driver.get("http://demo.guru99.com/test/radio.html");

        WebElement radio1 = driver.findElement(By.id("vfb-7-1"));
        WebElement radio2 = driver.findElement(By.id("vfb-7-2"));
        WebElement radio3 = driver.findElement(By.id("vfb-7-3"));

        System.out.println("Before clicking:");
        System.out.println("Radio 1 selected? " + radio1.isSelected());
        System.out.println("Radio 2 selected? " + radio2.isSelected());
        System.out.println("Radio 3 selected? " + radio3.isSelected());

        radio1.click();
        System.out.println("\nAfter clicking Radio 1:");
        System.out.println("Radio 1 selected? " + radio1.isSelected());
        System.out.println("Radio 2 selected? " + radio2.isSelected());
        System.out.println("Radio 3 selected? " + radio3.isSelected());
        Thread.sleep(2000);

        radio2.click();
        System.out.println("\nAfter clicking Radio 2:");
        System.out.println("Radio 1 selected? " + radio1.isSelected());
        System.out.println("Radio 2 selected? " + radio2.isSelected());
        System.out.println("Radio 3 selected? " + radio3.isSelected());

        WebElement check1 = driver.findElement(By.id("vfb-6-0"));
        WebElement check2 = driver.findElement(By.id("vfb-6-1"));
        WebElement check3 = driver.findElement(By.id("vfb-6-2"));
        check1.click();
        check2.click();
        
        System.out.println("\nCheckboxes status:");
        System.out.println("Checkbox 1 selected? " + check1.isSelected());
        System.out.println("Checkbox 2 selected? " + check2.isSelected());
        System.out.println("Checkbox 3 selected? " + check3.isSelected());
        
        Thread.sleep(3000);
        driver.quit();
    }
}