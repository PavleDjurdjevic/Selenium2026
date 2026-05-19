import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class DomaciZadatak1 {
    public static void main(String [] args) {
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (int i = 0; i < 4; i++) {
            js.executeScript("window.open()");
        }

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

        for(int i=0; i< tabs.size(); i++){
            driver.switchTo().window(tabs.get(i));
            switch (i){
                case 0:
                    driver.navigate().to("https://www.wikipedia.org/");
                    break;
                case 1:
                    driver.navigate().to("https://www.github.com/");
                    break;
                case 2:
                    driver.navigate().to("https://www.reddit.com/");
                    break;
                case 3:
                    driver.navigate().to("https://www.bbc.com/");
                    break;
                case 4:
                    driver.navigate().to("https://www.joberty.com/");
            }
            System.out.println(driver.getTitle());
        }

        for(int i=0; i<6; i++){
            driver.switchTo().window(tabs.get(i));
            if(!driver.getTitle().contains("GitHub") && !driver.getTitle().contains("Reddit")){
                driver.close();
            }
        }
    }
}
