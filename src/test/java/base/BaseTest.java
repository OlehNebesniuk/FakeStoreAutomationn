package base;

import common.CommonActions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import pages.BasePage;
import pages.cart_page.CartPage;
import pages.fake_store_list.HomePage;
import pages.fake_store_list.ProductList;
import pages.login_page.LoginPage;
import pages.product_details.ProductDetails;

import static common.Config.CLEAR_COOKIES_AND_STORAGE;
import static common.Config.CLOSE_BROWSER;
import static constants.Constants.Urls.HOME_PAGE;

public class BaseTest {
    protected static WebDriver driver;
    protected BasePage basePage;
    protected ProductList productList;
    protected ProductDetails productDetails;
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected CartPage cartPage;

    @BeforeSuite
    public void initialSetUp() {
        if (driver == null) {
            driver = CommonActions.createDriver();
        }
    }
    @BeforeClass
    public void setUp() {
        basePage = new BasePage(driver);
        productList = new ProductList(driver);
        productDetails = new ProductDetails(driver);
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        cartPage = new CartPage(driver);

        homePage.open(HOME_PAGE);

    }
    @AfterTest
    public void clearCookies() {
        if (CLEAR_COOKIES_AND_STORAGE) {
            driver.manage().deleteAllCookies();
            ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
        }
    }
    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        if (CLOSE_BROWSER) {
            driver.quit();
            driver = null;
        }
    }
}
