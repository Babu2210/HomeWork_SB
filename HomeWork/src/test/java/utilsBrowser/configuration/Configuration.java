package utilsBrowser.configuration;

import java.util.Properties;

public class Configuration {

    private final String sauceDemoUrl;
    private final String richEditorUrl;
    private final String guru99Url;
    private final String apiBaseUrl;
    private final String apiUsersEndpoint;

    public Configuration(Properties properties) {
        this.sauceDemoUrl = properties.getProperty("sauceDemoUrl");
        this.richEditorUrl = properties.getProperty("richEditorUrl");
        this.guru99Url = properties.getProperty("guru99Url");
        this.apiBaseUrl = properties.getProperty("apiBaseUrl");
        this.apiUsersEndpoint = properties.getProperty("apiUsersEndpoint");
    }

    public String getSauceDemoUrl() {
        return sauceDemoUrl;
    }

    public String getRichEditorUrl() {
        return richEditorUrl;
    }

    public String getGuru99Url() {
        return guru99Url;
    }

    public String getApiBaseUrl() {
        return apiBaseUrl;
    }

    public String getApiUsersEndpoint() {
        return apiUsersEndpoint;
    }
}
