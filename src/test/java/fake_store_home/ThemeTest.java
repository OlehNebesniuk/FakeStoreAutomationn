package fake_store_home;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static constants.Constants.ExpectedData.*;

public class ThemeTest extends BaseTest {
    private String currentTheme() {
        return homePage.getCurrentThemeColor();
    }

    @Test(priority = 1)
    public void checkDefaultTheme() {
        Assert.assertEquals(currentTheme(), LIGHT_THEME_RGB, "Default theme is not Light");
    }

    @Test(priority = 2)
    public void checkDarkTheme() {
        homePage.clickTheme();
        Assert.assertEquals(currentTheme(), DARK_THEME_RGB, "Theme is not changed to Dark");
    }
}
