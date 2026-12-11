package testPackage.pages.template;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import utils.FluentWaitFactory;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Locale;

public abstract class BaseTest {
    //protected WebDriver driver;
    protected FluentWait<WebDriver> wait;
    protected static ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<>() ;
    @BeforeMethod
    public void setupBrowser() throws MalformedURLException {
        String browser = ConfigReader.getProperty("TargetBrowser").toLowerCase(Locale.ROOT);

        URL gridUrl = URI.create("http://localhost:4444").toURL();
        switch (browser) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                if (Boolean.parseBoolean(System.getenv("CI"))) {
                    options.addArguments("--headless=new", "--window-size=1920,1080");
                } else {
                    options.addArguments("--start-maximized");
                }
                driver.set(new RemoteWebDriver(gridUrl, options));
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                driver.set(new RemoteWebDriver(gridUrl, options));
                driver.get().manage().window().maximize();
            }
            default -> throw new IllegalArgumentException(
                    "Unsupported TargetBrowser '" + browser + "' in config.properties. Use chrome or firefox.");
        }
        driver.get().setFileDetector(new LocalFileDetector());
        wait = FluentWaitFactory.forDriver(getDriver());

    }
    public static WebDriver getDriver() {
        return driver.get();
    }
    @AfterMethod
    public void tearDownBrowser() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }
}
