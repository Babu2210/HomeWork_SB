package utilsBrowser.browserSetting;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.HashMap;

public class ChromeSettings implements BrowserSettings {

    private final DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
    private final ChromeOptions chromeOptions = new ChromeOptions();
    private final HashMap<String, Object> chromePrefs = new HashMap<>();

    @Override
    public DesiredCapabilities getDesiredCapabilities() {
        return desiredCapabilities;
    }

    @Override
    public HashMap<String, Object> getPreferences() {
        return chromePrefs;
    }

    private ChromeOptions addAll() {
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        chromeOptions.setExperimentalOption("prefs", chromePrefs);
        chromeOptions.addArguments("--disable-gpu");
        chromeOptions.addArguments("--remote-allow-origins=*");
        chromeOptions.addArguments("--disable-notifications");
        return chromeOptions;
    }

    @Override
    public WebDriver getDriver() {
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver(addAll());
    }
}
