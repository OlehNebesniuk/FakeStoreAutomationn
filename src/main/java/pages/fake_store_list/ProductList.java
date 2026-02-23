package pages.fake_store_list;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.BasePage;
import pages.product_details.ProductDetails;

import java.time.Duration;
import java.util.List;

import static constants.Сonstants.ExpectedData.EXPECTED_PRODUCTS_COUNT;

public class ProductList extends BasePage {
    public ProductList(WebDriver driver) {
        super(driver);
    }
    private final By products = By.cssSelector(".card-content");
    private final By productImages = By.cssSelector(".card-image img");
    private String productCardByIndex = ".column:nth-child(%d) .card-image img";

    public ProductList countOFProducts() {
        List<WebElement> allCards = waitAllElements(products);
        int count = allCards.size();
        Assert.assertEquals(count, EXPECTED_PRODUCTS_COUNT, "Count of products is not equal to 20");
        return this;
    }
    public ProductList checkAllImagesAreVisible() {
        List<WebElement> images = waitAllElements(productImages);
        for (WebElement image : images) {
            waitImageIsLoaded(image);
        }
        return this;
    }
    public ProductDetails openProductDetailsByIndex(int index) {
        By dynamicLocator = By.cssSelector(String.format(productCardByIndex, index));
        WebElement productCard = waitElementIsVisible(dynamicLocator);
        scrollToElement(productCard);
        productCard.click();
        return new ProductDetails(driver);
    }
}

