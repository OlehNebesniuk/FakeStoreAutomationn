package product_details_test;

import base.BaseTest;
import org.testng.annotations.Test;
import utils.RandomUtils;

import static constants.Сonstants.ProdactData.*;
import static constants.Сonstants.urls.homePage;

public class ProductDetailsTest extends BaseTest {

    @Test
    public void verifyProductDetailsPage() {
        basePage.open(homePage);
        int index = RandomUtils.getRandomInt(MIN_PRODUCT_INDEX, MAX_PRODUCT_INDEX);
        productDetails = productList.openProductDetailsByIndex(index);
        productDetails
                .CheckProductInfo()
                .CheckProductImageIsLoaded();
    }
}
