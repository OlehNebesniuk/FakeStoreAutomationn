package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.JSUtils;

import java.time.Duration;
import java.util.List;

import static constants.Constants.Timeouts.EXPLICIT_WAIT;

public class BasePage {
    protected WebDriver driver;
    protected JSUtils jsUtils;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.jsUtils = new JSUtils(driver);
    }

    protected WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
    }

    public void open(String url) {
        driver.get(url);
    }
    public WebElement waitElementIsVisible(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public List<WebElement> waitAllElements(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }
    public void waitImageIsLoaded(WebElement image) {
        getWait().until(driver -> (Boolean) jsUtils.executeJS(
                        "return arguments[0].complete && " +
                                "typeof arguments[0].naturalWidth != 'undefined' && " +
                                "arguments[0].naturalWidth > 0", image));
    }
    public void scrollToElement(WebElement element) {
        jsUtils.scrollToElement(element);
    }
}
