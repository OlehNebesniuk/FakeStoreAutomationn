package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JSUtils {
    private final JavascriptExecutor js;

    public JSUtils(WebDriver driver) {
        this.js = (JavascriptExecutor) driver;
    }
    public Object executeJS(String script, Object... args) {
        return js.executeScript(script, args);
    }
    public void scrollToElement(WebElement element) {
        executeJS("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", element);
    }
    public void clickJS(WebElement element) {
        executeJS("arguments[0].click();", element);
    }
}
