import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    protected static WebDriver driver;
    protected static String browser = System.getProperty("browser", "chrome");
    protected static String where = System.getProperty("where", "local");

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        if (driver == null) {
            if ("grid".equalsIgnoreCase(where)) {
                DesiredCapabilities caps = new DesiredCapabilities();
                caps.setBrowserName(browser);
                driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), caps);
            } else {
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.manage().window().maximize();
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
