package pages.login_page;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.BasePage;
import pages.fake_store_list.HomePage;

import static constants.Constants.Urls.HOME_PAGE;
import static constants.Constants.loginInputs.PASSWORD;
import static constants.Constants.loginInputs.USERNAME;

public class LoginPage extends BasePage {
    public LoginPage (WebDriver driver) {
        super(driver);
    }
    Actions actions = new Actions(driver);
    private final By usernameInput = By.xpath("//input[@placeholder = 'Enter Username']");

    public HomePage login() {
        actions.click(waitElementIsVisible(usernameInput))
                .sendKeys(USERNAME, Keys.TAB,  PASSWORD, Keys.TAB, Keys.ENTER)
                .perform();

        try {
            Alert alert = getWait().until(ExpectedConditions.alertIsPresent());
            alert.accept();
        } catch (TimeoutException e) {
            String currentUrl = driver.getCurrentUrl();
            Assert.assertEquals(currentUrl, HOME_PAGE, "User is not redirected to Home page after login");
        }
        return new HomePage(driver);
    }
}
