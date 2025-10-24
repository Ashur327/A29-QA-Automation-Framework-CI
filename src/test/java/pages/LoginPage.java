package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By submitButton = By.id("login");
    private By errorMessage = By.id("error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
        return this;
    }

    public HomePage submit() {
        driver.findElement(submitButton).click();
        return new HomePage(driver);
    }

    public boolean isErrorShown() {
        return !driver.findElements(errorMessage).isEmpty();
    }

    public WebElement getErrorElement() {
        return driver.findElement(errorMessage);
    }
}
