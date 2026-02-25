package pages.login_page;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import pages.BasePage;

import static constants.Constants.loginInputs.PASSWORD;
import static constants.Constants.loginInputs.USERNAME;

public class LoginPage extends BasePage {
    public LoginPage (WebDriver driver) {
        super(driver);
    }
    Actions actions = new Actions(driver);
    private final By usernameInput = By.xpath("//input[@placeholder = 'Enter Username']");

    public void login() {
        actions.click(waitElementIsVisible(usernameInput))
                .sendKeys(USERNAME, Keys.TAB,  PASSWORD, Keys.TAB, Keys.ENTER)
                .perform();
        try {
            Alert alert = getWait().until(ExpectedConditions.alertIsPresent());
            alert.accept();
        } catch (TimeoutException e) {
        }
        String token = (String) jsUtils.executeJS("return window.localStorage.getItem('auth_token');");
        Assert.assertNotNull(token, "auth_token is not present in localStorage after login");
        Assert.assertFalse(token.isEmpty(), "auth_token value is empty after login");
    }
}
