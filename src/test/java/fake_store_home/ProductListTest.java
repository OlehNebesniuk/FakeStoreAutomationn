package fake_store_home;

import base.BaseTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static constants.Сonstants.urls.homePage;

public class ProductListTest extends BaseTest {

    @BeforeClass
    public void openProductPage() {
        basePage.open(homePage);
    }

    @Test
    public void checkCountOfProducts(){
        productList.countOFProducts();
    }
    @Test
    public void checkProductImagesPresence() {
        productList.checkAllImagesAreVisible();
    }
}
