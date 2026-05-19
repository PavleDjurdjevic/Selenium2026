import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak4 {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com/");

        WebElement searchBarById = driver.findElement(By.id("sb_form_q"));
        searchBarById.sendKeys("Wikipedia");
        searchBarById.sendKeys(Keys.ENTER);

        WebElement wikipedia = driver.findElement(By.linkText("Wikipedia"));
        wikipedia.click();

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(tabs.get(1));

        WebElement searchWiki = driver.findElement(By.id("searchInput"));
        searchWiki.sendKeys("Nikola Tesla");
        searchWiki.sendKeys(Keys.ENTER);
    }
}
