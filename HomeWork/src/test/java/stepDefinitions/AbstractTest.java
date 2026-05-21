package stepDefinitions;

import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilsBrowser.browserSetting.BrowserFactory;
import utilsBrowser.browserSetting.BrowserSettings;
import utilsBrowser.browserSetting.ChromeSettings;
import utilsBrowser.browserSetting.FirefoxSettings;
import utilsBrowser.configuration.Configuration;
import utilsBrowser.configuration.ConfigurationProvider;

import java.util.HashMap;
import java.util.Map;

public abstract class AbstractTest {

    private static final Logger logger = LoggerFactory.getLogger(AbstractTest.class);

    public static final String environment = System.getProperty("environment", "qa");
    private static final String browser = System.getProperty("browser", "chrome");

    protected WebDriver driver;

    protected static final ConfigurationProvider configurationProvider = new ConfigurationProvider();
    protected final Configuration configuration = configurationProvider.getConfiguration(environment);

    public WebDriver getDriver() {
        return driver;
    }

    private BrowserSettings getBrowserSettings() {
        switch (browser.toLowerCase()) {
            case "firefox":
                return new FirefoxSettings();
            case "chrome":
            default:
                return new ChromeSettings();
        }
    }

    public void setUp() {
        BrowserSettings browserSettings = getBrowserSettings();
        Map<String, BrowserSettings> props = new HashMap<>();
        props.put(browser, browserSettings);
        driver = BrowserFactory.getBrowser(props);
        driver.manage().window().maximize();
        logger.info("Browser '{}' launched, window maximized to {}",
                browser, driver.manage().window().getSize());
    }

    public void openUrl(String url) {
        logger.info("Opening URL: {}", url);
        driver.get(url);
    }

    @AfterEach
    public void close() {
        if (driver != null) {
            logger.info("Closing the browser");
            driver.quit();
        }
    }
}
