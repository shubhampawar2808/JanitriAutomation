package tests;

import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginValidCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("student", "Password123");
    }
}


