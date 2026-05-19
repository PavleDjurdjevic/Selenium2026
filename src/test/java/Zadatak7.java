import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Zadatak7 {
    WebDriver driver;

    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");
    }

    @Test
    public void validLogin() throws InterruptedException {
        WebElement username = driver.findElement(By.id("user-name"));
        username.clear();
        WebElement password = driver.findElement(By.id("password"));
        password.clear();
        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        WebElement loginButton = driver.findElement(By.id("login-button"));
        String loginUrl = driver.getCurrentUrl();
        loginButton.click();
        Thread.sleep(3000);
        String actualUrl = driver.getCurrentUrl();
        Assert.assertNotEquals(actualUrl, loginUrl);
        WebElement hamMenu = driver.findElement(By.id("react-burger-menu-btn"));
        hamMenu.click();
        WebElement logoutButon = driver.findElement(By.id("logout_sidebar_link"));
        logoutButon.click();
    }

    @Test
    public void logout() throws InterruptedException {
        WebElement username = driver.findElement(By.id("user-name"));
        username.clear();
        WebElement password = driver.findElement(By.id("password"));
        password.clear();
        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        Thread.sleep(3000);
        WebElement hamMenu = driver.findElement(By.id("react-burger-menu-btn"));
        hamMenu.click();

        WebElement logoutButon = driver.findElement(By.id("logout_sidebar_link"));
        logoutButon.click();
    }
}
