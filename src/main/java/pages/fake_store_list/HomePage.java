package pages.fake_store_list;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import pages.login_page.LoginPage;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }
    private final By themeToggle = By.id("toggle-theme");
    private final By pageBody =  By.tagName("html");
    private final By profileButton = By.cssSelector(".fas.fa-user");

    public void clickTheme () {
        waitElementIsVisible(themeToggle).click();
    }
    public String getCurrentThemeColor () {
        return waitElementIsVisible(pageBody).getCssValue("background-color");
    }
    public LoginPage clickProfileButton () {
        waitElementIsVisible(profileButton).click();
        return new LoginPage(driver);
    }
}
