package pages.product_details;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.BasePage;

import static constants.Constants.Urls.HOME_PAGE;

public class ProductDetails extends BasePage {
    public ProductDetails(WebDriver driver) {
        super(driver);
    }
    private final By mainImage = By.cssSelector("figure.image img");
    private final By productName = By.cssSelector(".card-content p.title");
    private final By productDescription = By.xpath("//p[contains(@class, 'subtitle')]/following-sibling::p");
    private final By productPrice = By.cssSelector(".card-content p.subtitle");
    private final By addToCartBtn = By.xpath("//span[text() = 'Add to Cart']");
    private final By backToProductsBtn = By.xpath("//a[text() = 'Products']");
    private final By shoppingCartBtn = By.xpath("//button[@class = 'button is-pulled-right']");

    public ProductDetails checkProductImageIsLoaded() {
        WebElement productImage = waitElementIsVisible(mainImage);
        waitImageIsLoaded(productImage);
        return this;
    }
    public ProductDetails checkProductInfo () {
        String name = waitElementIsVisible(productName).getText();
        Assert.assertFalse(name.isEmpty(), "Product name is empty!");

        String description = waitElementIsVisible(productDescription).getText();
        Assert.assertFalse(description.isEmpty(), "Product description is empty!");

        String price = waitElementIsVisible(productPrice).getText();
        Assert.assertTrue(price.contains("₹") || price.matches(".*\\d.*"),
                "Price is displayed incorrect: " + price);
        return this;
    }
    public void addProductToCard () {
        waitElementIsVisible(addToCartBtn).click();
    }
    public void backToProductsBtn () {
        waitElementIsVisible(backToProductsBtn).click();
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, HOME_PAGE, "Back to Products button is not function");
    }
    public void openCart () {
        waitElementIsVisible(shoppingCartBtn).click();
    }
}
