package pages.fake_store_list;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.BasePage;
import pages.product_details.ProductDetails;
import java.util.List;

import static constants.Constants.ExpectedData.EXPECTED_PRODUCTS_COUNT;

public class ProductList extends BasePage {
    public ProductList(WebDriver driver) {
        super(driver);
    }
    private final By products = By.cssSelector(".card-content");
    private final By productImages = By.cssSelector(".card-image img");
    private String productCardByIndex = ".column:nth-child(%d) .card-image img";

    public void countOfProducts() {
        List<WebElement> allCards = waitAllElements(products);
        int count = allCards.size();
        Assert.assertEquals(count, EXPECTED_PRODUCTS_COUNT, "Count of products is not equal to 20");
    }
    public void checkAllImagesAreVisible() {
        List<WebElement> images = waitAllElements(productImages);
        for (WebElement image : images) {
            waitImageIsLoaded(image);
        }
    }
    public ProductDetails openProductDetailsByIndex(int index) {
        By dynamicLocator = By.cssSelector(String.format(productCardByIndex, index));
        WebElement productCard = waitElementIsVisible(dynamicLocator);
        scrollToElement(productCard);
        productCard.click();
        return new ProductDetails(driver);
    }
}

