package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    private By createPlaylistButton = By.id("createPlaylist");
    private By playlistItems = By.cssSelector(".playlist-item");

    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement getCreatePlaylistButton() {
        return wait.until(ExpectedConditions.elementToBeClickable(createPlaylistButton));
    }

    public int getNumberOfPlaylist() {
        return driver.findElements(playlistItems).size();
    }

    public void createPlaylist(String name) {
        getCreatePlaylistButton().click();
        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("playlistName")));
        nameInput.sendKeys(name);
        WebElement submitBtn = driver.findElement(By.id("submitPlaylist"));
        submitBtn.click();
        // wait until new playlist appears
        wait.until(d -> getNumberOfPlaylist() > 0);
    }

    public boolean isLoggedIn() {
        return !driver.findElements(createPlaylistButton).isEmpty();
    }
}
