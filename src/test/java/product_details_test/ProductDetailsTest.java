package product_details_test;

import base.BaseTest;
import org.testng.annotations.Test;
import utils.RandomUtils;
import static utils.RandomUtils.getIndex;

public class ProductDetailsTest extends BaseTest {

    @Test
    public void verifyProductDetailsPage() {
        productDetails = productList.openProductDetailsByIndex(getIndex());
        productDetails
                .checkProductInfo()
                .checkProductImageIsLoaded();
    }

}
