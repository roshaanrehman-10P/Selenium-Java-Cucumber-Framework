package config;

import java.io.IOException;
import java.util.Properties;
import java.io.InputStream;

public class ConfigReader {
    private Properties properties;

    public ConfigReader() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")){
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

        // Check for the environment variable first
        if (headlessEnv != null) {
            return Boolean.parseBoolean(headlessEnv);
        }

        // If the environment variable is not set, check the property
        return Boolean.parseBoolean(headlessProp);
    }
}
