package login_test;

import base.BaseTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void checkLogin(){
        homePage.clickProfileButton();
        loginPage.login();
    }
}
