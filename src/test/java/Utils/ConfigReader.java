package Utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final String LOCAL_CONFIG_FILE = "config.local.properties";
    private static final Properties PROPERTIES = loadAll();

    private ConfigReader() {

    }

    public static String getRequired(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required property: " + key);
        }
        return value.trim();

    }

    public static String getOptional(String key, String defaultValue) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return value.trim();

    }

    private static Properties loadAll() {
        Properties properties = new Properties();
        loadInto(properties, CONFIG_FILE, true);
        loadInto(properties, LOCAL_CONFIG_FILE, false);
        return properties;
    }

    private static void loadInto(Properties target, String fileName, boolean mandatory) {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                if (mandatory) {
                    throw new IllegalStateException("Configuration file not found: " + fileName);
                }
                return;
            }
            target.load(input);

        } catch (IOException e) {
            throw new IllegalStateException("Unable to read the config: " + fileName, e);
        }
    }
}
