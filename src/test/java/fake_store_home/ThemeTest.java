package fake_store_home;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static constants.Сonstants.ExpectedData.*;
import static constants.Сonstants.urls.homePage;

public class ThemeTest extends BaseTest {
    private String currentTheme() {
        return header.getCurrentTheme();
    }

   @BeforeClass
   public void openHomePage() {
       basePage.open(homePage);
   }

    @Test(priority = 1)
    public void checkDefaultTheme() {
        Assert.assertEquals(currentTheme(), LIGHT_THEME_RGB, "Default theme is not Light");
    }

    @Test(priority = 2)
    public void checkDarkTheme() {
        header.clickTheme();
        Assert.assertEquals(currentTheme(), DARK_THEME_RGB, "Theme is not changed to Dark");
    }
}
