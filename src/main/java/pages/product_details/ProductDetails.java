package pages.product_details;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.BasePage;

public class ProductDetails extends BasePage {
    public ProductDetails(WebDriver driver) {
        super(driver);
    }
    private final By mainImage = By.cssSelector("figure.image img");
    private final By productName = By.cssSelector(".card-content p.title");
    private final By productDescription = By.xpath("//p[contains(@class, 'subtitle')]/following-sibling::p");
    private final By productPrice = By.cssSelector(".card-content p.subtitle");

    public ProductDetails CheckProductImageIsLoaded () {
        WebElement productImage = waitElementIsVisible(mainImage);
        waitImageIsLoaded(productImage);
        return this;
    }
    public ProductDetails CheckProductInfo () {
        String name = waitElementIsVisible(productName).getText();
        Assert.assertFalse(name.isEmpty(), "Product name is empty!");

        String description = waitElementIsVisible(productDescription).getText();
        Assert.assertFalse(description.isEmpty(), "Product description is empty!");

        String price = waitElementIsVisible(productPrice).getText();
        Assert.assertTrue(price.contains("₹") || price.matches(".*\\d.*"),
                "Price is displayed incorrect: " + price);
        return this;
    }
}
