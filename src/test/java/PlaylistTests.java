import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

import java.time.Duration;

public class PlaylistTests extends BaseTest {
    private WebDriverWait wait;

    @BeforeMethod
    public void setupBrowser() throws Exception {
        setUp();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void createPlaylist() {
        HomePage homePage = new LoginPage(driver)
                .enterEmail("demo@class.com")
                .enterPassword("te$t$tudent")
                .submit();

        wait.until(ExpectedConditions.elementToBeClickable(homePage.getCreatePlaylistButton()));
        int initial = homePage.getNumberOfPlaylist();
        homePage.createPlaylist("name");
        wait.until(d -> homePage.getNumberOfPlaylist() == initial + 1);
        int updated = homePage.getNumberOfPlaylist();
        Assert.assertEquals(updated, initial + 1, "Playlist not created");
    }
}
