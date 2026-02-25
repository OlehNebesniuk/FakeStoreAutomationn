package fake_store_home;

import base.BaseTest;
import org.testng.annotations.Test;

public class ProductListTest extends BaseTest {

    @Test
    public void checkCountOfProducts(){
        productList.countOfProducts();
    }
    @Test
    public void checkProductImagesPresence() {
        productList.checkAllImagesAreVisible();
    }
}
