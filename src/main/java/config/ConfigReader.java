package config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Logger logger = LoggerFactory.getLogger(ConfigReader.class);  // Create logger instance
    private Properties properties;

    public ConfigReader() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                System.out.println("Sorry, unable to find config.properties");
                return;
            }
            properties.load(input);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getUrl() {
        return System.getenv("APP_URL") != null ? System.getenv("APP_URL") : properties.getProperty("app.url");
    }

    public String getBrowser() {
        return System.getenv("BROWSER") != null ? System.getenv("BROWSER") : properties.getProperty("browser");
    }

    public boolean getHeadless() {
        String headlessEnv = System.getenv("HEADLESS");
        String headlessProp = properties.getProperty("headless");

        // Log the value of headlessProp
        logger.info("Value of headlessProp from properties file: {}", headlessProp);

        // Check for the environment variable first
        if (headlessEnv != null) {
            return Boolean.parseBoolean(headlessEnv);
        }

        // If the environment variable is not set, check the property
        return Boolean.parseBoolean(headlessProp);
    }
}
