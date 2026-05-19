import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class DomaciZadatak2 {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String firstURL = "https://www.saucedemo.com/";
        String secondURL = driver.getCurrentUrl();
        Assert.assertNotEquals(secondURL, firstURL);

        driver.findElement(By.id("react-burger-menu-btn")).click();

        Thread.sleep(1000);

        WebElement logout = driver.findElement(By.id("logout_sidebar_link"));
        Assert.assertTrue(logout.isDisplayed());

        logout.click();

        driver.findElement(By.id("user-name")).sendKeys("incorrectUsername");
        driver.findElement(By.id("password")).sendKeys("incorrectPassword");
        driver.findElement(By.id("login-button")).click();

        String expectedURL = "https://www.saucedemo.com/";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        WebElement errMessage = driver.findElement(By.className("error-button"));
        Assert.assertTrue(errMessage.isDisplayed());
    }
}
