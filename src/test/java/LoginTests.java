import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

import java.time.Duration;

public class LoginTests extends BaseTest {
    private WebDriverWait wait;

    @BeforeMethod
    public void setupBrowser() throws Exception {
        setUp();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void LoginTest() {
        HomePage homePage = new LoginPage(driver)
                .enterEmail("ashur.yonan2testpro.io")
                .enterPassword("3Jedii327!")
                .submit();
        wait.until(ExpectedConditions.urlContains("home")); // replace with actual home URL part
        Assert.assertTrue(homePage.isLoggedIn());
    }

    @Test
    public void LoginInvalidPasswordTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage
                .enterEmail("demo@class.com")
                .enterPassword("incorrectpassword")
                .submit();
        wait.until(ExpectedConditions.visibilityOf(loginPage.getErrorElement()));
        Assert.assertTrue(loginPage.isErrorShown(), "No error shown on Login page");
    }
}
