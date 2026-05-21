package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class JsonUtils {

    private static final Logger logger = LoggerFactory.getLogger(JsonUtils.class);
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonUtils() {
    }

    public static <T> T readFromClasspath(String resourcePath, Class<T> type) {
        try (InputStream in = JsonUtils.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IOException("Resource not found on classpath: " + resourcePath);
            }
            return MAPPER.readValue(in, type);
        } catch (IOException e) {
            logger.error("Failed to read JSON resource: {}", resourcePath, e);
            throw new RuntimeException(e);
        }
    }

    public static <T> T readFromFile(File file, Class<T> type) {
        try {
            return MAPPER.readValue(file, type);
        } catch (IOException e) {
            logger.error("Failed to read JSON file: {}", file.getAbsolutePath(), e);
            throw new RuntimeException(e);
        }
    }

    public static JsonNode parse(String jsonContent) {
        try {
            return MAPPER.readTree(jsonContent);
        } catch (IOException e) {
            logger.error("Failed to parse JSON content", e);
            throw new RuntimeException(e);
        }
    }
}
