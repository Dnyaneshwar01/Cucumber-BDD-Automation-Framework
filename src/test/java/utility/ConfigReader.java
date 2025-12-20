package utility;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties properties = new Properties();
    private static final String CONFIG_FILE = "config/config.properties";

    static {
        try (InputStream inputStream = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {

            if (inputStream == null) {
                throw new RuntimeException("Config file not found in classpath: " + CONFIG_FILE);
            }
            properties.load(inputStream);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config file: " + CONFIG_FILE, e);
        }
    }

    /**
     * Reads value from config file or system property
     * @param key
     * @return
     */

    public static String getProperty(String key) {
        String value = System.getProperty(key);

        if (value == null) {
            value = properties.getProperty(key);
        }

        if (value == null) {
            throw new RuntimeException("Property not found for key: " + key);
        }
        return value.trim();
    }
}
