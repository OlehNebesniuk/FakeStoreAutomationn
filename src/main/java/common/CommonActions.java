package common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

import static common.Config.BROWSER;
import static constants.Сonstants.TimeoutVariable.IMPLICIT_WAIT;

public class CommonActions {
    public static WebDriver createDriver() {
        WebDriver driver = null;

        switch (BROWSER) {
            case "chrome":
                driver = new ChromeDriver();
                break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
            case "edge":
                driver = new EdgeDriver();
                break;
            default:
                throw new RuntimeException("Incorrect browser name: " + BROWSER);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
        return driver;
    }
}
