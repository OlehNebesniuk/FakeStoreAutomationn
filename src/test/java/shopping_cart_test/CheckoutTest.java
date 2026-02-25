package shopping_cart_test;

import base.BaseTest;
import org.testng.annotations.Test;

import static utils.RandomUtils.getIndex;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutTest() {
        productList.openProductDetailsByIndex(getIndex());
        productDetails.addProductToCard();
        productDetails.openCart();
        cartPage.checkoutProduct();
    }
     @Test
    public void deleteFromCartTest() {
        productList.openProductDetailsByIndex(getIndex());
        productDetails.addProductToCard();
        productDetails.openCart();
        cartPage.deleteProductFromCart();
    }
}
