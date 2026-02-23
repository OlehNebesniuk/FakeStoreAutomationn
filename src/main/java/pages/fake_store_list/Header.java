package pages.fake_store_list;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class Header extends BasePage {
    public Header(WebDriver driver) {
        super(driver);
    }
    private final By themeToggle = By.id("theme-icon");
    private final By colorBackground =  By.tagName("body");

    public Header clickTheme () {
        waitElementIsVisible(themeToggle).click();

        return this;
    }
    public String getCurrentTheme () {
        String theme = waitElementIsVisible(colorBackground).getCssValue("background-color");
        return theme;
    }
}
