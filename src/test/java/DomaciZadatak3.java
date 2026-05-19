import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class DomaciZadatak3 {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        driver.manage().window().maximize();
        driver.navigate().to("https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574/ref=sr_1_2?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2");
        driver.findElement(By.id("add-to-cart-button")).click();

        WebElement bookImage = driver.findElement(By.id("add-to-cart-confirmation-image"));
        Assert.assertTrue(bookImage.isDisplayed());

        WebElement confirmTitle = driver.findElement(By.id("NATC_SMART_WAGON_CONF_MSG_SUCCESS"));
        Assert.assertTrue(confirmTitle.isDisplayed());

        driver.findElement(By.linkText("Go to Cart")).click();

        WebElement cartTitle = driver.findElement(By.id("sc-active-items-header"));
        Assert.assertTrue(cartTitle.isDisplayed());

        WebElement bookTitle = driver.findElement(By.className("a-truncate-cut"));
        Assert.assertTrue(bookTitle.isDisplayed());

        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

        WebElement cartEmptyTitle = driver.findElement(By.id("sc-empty-cart"));
        Assert.assertTrue(cartEmptyTitle.isDisplayed());
    }
}
