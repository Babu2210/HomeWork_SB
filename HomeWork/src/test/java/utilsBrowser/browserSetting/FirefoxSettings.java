package utilsBrowser.browserSetting;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.HashMap;

public class FirefoxSettings implements BrowserSettings {

    private final DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
    private final FirefoxOptions firefoxOptions = new FirefoxOptions();
    private final HashMap<String, Object> prefs = new HashMap<>();

    @Override
    public DesiredCapabilities getDesiredCapabilities() {
        return desiredCapabilities;
    }

    @Override
    public HashMap<String, Object> getPreferences() {
        return prefs;
    }

    @Override
    public WebDriver getDriver() {
        WebDriverManager.firefoxdriver().setup();
        return new FirefoxDriver(firefoxOptions);
    }
}
