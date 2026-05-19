import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak2 {
    public static void main(String [] args){
        //Zadatak 2
        //Otvoriti browser i jos 5 tabova
        //Na svakom tabu otvoriti URL po zelji
        //Zatvoriti sve tabove osim onog gde je otvoren Google

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.navigate().to("https://www.google.com");
        driver.manage().window().maximize();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        ArrayList<String> lista = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(lista.get(1));
        driver.navigate().to("https://www.youtube.com/");

        driver.switchTo().window(lista.get(2));
        driver.navigate().to("https://www.linkedin.com/home?originalSubdomain=rs");

        driver.switchTo().window(lista.get(3));
        driver.navigate().to("https://www.facebook.com/?locale=sr_RS");

        driver.switchTo().window(lista.get(4));
        driver.navigate().to("https://www.instagram.com/reel/DYMMtrjtHcf/?l=1");

        driver.switchTo().window(lista.get(5));
        driver.navigate().to("https://x.com/");


        for(int i=1; i<lista.size(); i++){
            driver.switchTo().window(lista.get(i));
            if(!driver.getCurrentUrl().equals("https://www.google.com"));
            driver.close();
        }
    }
}
