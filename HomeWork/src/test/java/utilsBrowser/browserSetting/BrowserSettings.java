package utilsBrowser.browserSetting;

import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.HashMap;

public interface BrowserSettings extends Browser {
    DesiredCapabilities getDesiredCapabilities();

    HashMap<String, Object> getPreferences();
}
