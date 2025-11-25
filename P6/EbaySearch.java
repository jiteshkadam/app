package practical;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class EbaySearch {
    public static void main(String[] args) {
        System.out.println("Roll no 28, Name Pramod Gurav");
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium_setup\\Selenium_setup\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();    
        driver.get("https://www.ebay.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("gh-ac")));
        searchBox.sendKeys("Apple Watches");
        WebElement categoryDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("gh-cat")));
        Select category = new Select(categoryDropdown);
        category.selectByVisibleText("Consumer Electronics");
        WebElement searchBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("gh-btn")));
        searchBtn.click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("ul.srp-results")));  
        List<WebElement> productTitles = driver.findElements(By.cssSelector("ul.srp-results li.s-item .s-item__title"));   
        System.out.println("\nFirst 5 search results for 'Apple Watches':");
        int count = 0;
        for (WebElement title : productTitles) {
            if (!title.getText().trim().isEmpty() && !title.getText().equalsIgnoreCase("Shop on eBay")) {
                System.out.println("- " + title.getText());
                count++;
                if (count == 5) {
                    break;
                }
            }
        }
        
        driver.quit();
    }
}