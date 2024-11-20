package utility;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager; // Import WebDriverManager
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class BrowserManager {
    private static WebDriver webDriver;

    public static WebDriver getDriver() {
        return webDriver;
    }

    public static void setupDriver() throws InterruptedException {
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
        switch (browser.toLowerCase()) {
            case "chrome":
                // Use WebDriverManager to set up ChromeDriver
                WebDriverManager.chromedriver().setup();

                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless");
                }
                chromeOptions.addArguments("start-maximized");
                return new ChromeDriver(chromeOptions);

            case "firefox":
                // Use WebDriverManager to set up GeckoDriver (Firefox)
                WebDriverManager.firefoxdriver().setup();

                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) {
                    firefoxOptions.addArguments("--headless");
                }
                firefoxOptions.addArguments("--start-maximized");
                return new FirefoxDriver(firefoxOptions);

            case "edge":
                // Use WebDriverManager to set up EdgeDriver
                WebDriverManager.edgedriver().setup();

                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) {
                    edgeOptions.addArguments("--headless");
                }
                edgeOptions.addArguments("start-maximized");
                return new EdgeDriver(edgeOptions);

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    public static void closeDriver() {
        if (webDriver != null) {
            webDriver.quit(); // Quits the driver and closes all associated windows
            webDriver = null; // Clear the reference
        }
    }
}
