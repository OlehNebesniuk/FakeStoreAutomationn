package pages.cart_page;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import pages.BasePage;


public class CartPage extends BasePage {
    public CartPage(WebDriver driver) {
        super(driver);
    }

    private final By continueShoppingBtn = By.xpath("//button[text()='Continue Shopping']");
    private final By checkoutBtn = By.xpath("//button[text()='Checkout']");
    private final By deleteProductBtn = By.xpath("//i[@class = 'fas fa-trash']");
    private final By plusQuantityBtn = By.xpath("//button[text()='+']");

    public void checkoutProduct() {
        waitElementIsVisible(plusQuantityBtn).click();
        waitElementIsVisible(checkoutBtn).click();
            Alert alert = getWait().until(ExpectedConditions.alertIsPresent());
            alert.accept();
            waitElementIsVisible(continueShoppingBtn).click();
    }
    public void deleteProductFromCart() {
        waitElementIsVisible(deleteProductBtn).click();
        waitElementIsVisible(continueShoppingBtn).click();
    }

}
