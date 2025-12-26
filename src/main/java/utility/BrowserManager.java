package utility;

import config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BrowserManager {
    private static WebDriver webDriver;

    public static WebDriver getDriver() {
        return webDriver;
    }

    public static void setupDriver() {
        ConfigReader configReader = new ConfigReader();
        String appUrl = configReader.getUrl();
        String browser = configReader.getBrowser();
        boolean headless = configReader.getHeadless();

        if (webDriver == null) {
            webDriver = createDriver(browser, headless);

            webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(90));
            webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        }

        try {
            webDriver.get(appUrl);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load URL: " + appUrl, e);
        }
    }

    private static WebDriver createDriver(String browser, boolean headless) {
        if (browser == null) {
            throw new IllegalArgumentException("Browser is null. Please set 'browser' in config.");
        }

        switch (browser.toLowerCase()) {
            case "chrome": {
                ChromeOptions options = new ChromeOptions();

                applyCommonChromiumHardening(options); // ✅ kills password prompts, etc.

                if (headless) {
                    options.addArguments("--headless=new");
                    options.addArguments("--window-size=1920,1080");
                } else {
                    options.addArguments("start-maximized");
                }

                return new ChromeDriver(options);
            }

            case "firefox": {
                FirefoxOptions options = new FirefoxOptions();

                // Firefox doesn't show Google Password Manager prompts, so nothing special needed.
                if (headless) {
                    options.addArguments("--headless");
                    options.addArguments("--width=1920");
                    options.addArguments("--height=1080");
                }

                WebDriver driver = new FirefoxDriver(options);
                if (!headless) {
                    driver.manage().window().maximize();
                }
                return driver;
            }

            case "edge": {
                EdgeOptions options = new EdgeOptions();

                applyCommonChromiumHardening(options); // ✅ Edge is Chromium too

                if (headless) {
                    options.addArguments("--headless=new");
                    options.addArguments("--window-size=1920,1080");
                } else {
                    options.addArguments("start-maximized");
                }

                return new EdgeDriver(options);
            }

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser +
                        " (supported: chrome, firefox, edge)");
        }
    }

    /**
     * Applies settings for Chromium-based browsers (Chrome/Edge) to prevent
     * automation from being interrupted by browser UI prompts like:
     * - "Change your password" (password leak detection prompt)
     * - "Save password?" bubble
     * - Notifications permission popups
     */
    private static void applyCommonChromiumHardening(ChromeOptions options) {
        Map<String, Object> prefs = new HashMap<>();

        // Disable "Save password?" and related password manager features
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        // Reduce UI interruptions
        prefs.put("profile.default_content_setting_values.notifications", 2); // block notifications

        options.setExperimentalOption("prefs", prefs);

        // Extra guards (helpful across Chrome versions)
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--guest");
        options.addArguments("--disable-save-password-bubble");

        // (Optional) Make automation a bit less noisy in some environments
        options.addArguments("--no-default-browser-check");
        options.addArguments("--no-first-run");
    }

    // Overload for EdgeOptions (same prefs/args API as ChromeOptions since Selenium 4)
    private static void applyCommonChromiumHardening(EdgeOptions options) {
        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.default_content_setting_values.notifications", 2);

        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--guest");
        options.addArguments("--disable-save-password-bubble");

        options.addArguments("--no-default-browser-check");
        options.addArguments("--no-first-run");
    }

    public static void closeDriver() {
        if (webDriver != null) {
            try {
                webDriver.quit();
            } finally {
                webDriver = null;
            }
        }
    }
}
