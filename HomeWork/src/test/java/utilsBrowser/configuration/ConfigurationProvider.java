package utilsBrowser.configuration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigurationProvider {

    private static final Logger logger = LoggerFactory.getLogger(ConfigurationProvider.class);
    private Properties properties;

    private Properties getProperties(String environment) throws IOException {
        String env = System.getProperty("ENV", environment);
        Properties properties = new Properties();
        try (InputStream in = getClass().getResourceAsStream("/config/" + env + ".properties")) {
            if (in == null) {
                throw new IOException("Configuration file not found: /config/" + env + ".properties");
            }
            properties.load(in);
        }
        return properties;
    }

    public Configuration getConfiguration(String environment) {
        try {
            properties = getProperties(environment);
        } catch (IOException e) {
            logger.error("Failed to load properties for environment: {}", environment, e);
            throw new RuntimeException(e);
        }
        return new Configuration(properties);
    }
}
