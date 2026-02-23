package base;

import common.CommonActions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import pages.BasePage;
import pages.fake_store_list.Header;
import pages.fake_store_list.ProductList;
import pages.product_details.ProductDetails;

import static common.Config.*;

public class BaseTest {
    protected static WebDriver driver;
    protected BasePage basePage;
    protected ProductList productList;
    protected ProductDetails productDetails;
    protected Header header;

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
        header = new Header(driver);
    }
    @AfterTest
    public void ClearCookies() {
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
