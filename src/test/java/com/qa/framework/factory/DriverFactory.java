
package com.qa.framework.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Locale;

/**
 * Creates and manages a WebDriver instance for the current thread.
 */
public final class DriverFactory {

    private static final String BROWSER_PROPERTY = "qa.browser";
    private static final String HEADLESS_PROPERTY = "qa.headless";
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
        // Utility class
    }

    /**
     * Returns the current thread's driver, creating it on the first call.
     * Configure the browser with -Dqa.browser=chrome|firefox|edge (defaults to chrome).
     */
    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();

        if (driver == null) {
            driver = createDriver(System.getProperty(BROWSER_PROPERTY, "chrome"));
            DRIVER.set(driver);
        }

        return driver;
    }

    /**
     * Closes and removes the current thread's driver, if one exists.
     */
    public static void quitDriver() {
        WebDriver driver = DRIVER.get();

        try {
            if (driver != null) {
                driver.quit();
            }
        } finally {
            DRIVER.remove();
        }
    }

    private static WebDriver createDriver(String browser) {
        boolean headless = Boolean.parseBoolean(
                System.getProperty(HEADLESS_PROPERTY, "false")
        );

        return switch (browser.trim().toLowerCase(Locale.ROOT)) {
            case "chrome" -> new ChromeDriver(chromeOptions(headless));
            case "firefox" -> new FirefoxDriver(firefoxOptions(headless));
            case "edge" -> new EdgeDriver(edgeOptions(headless));
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + browser + "'. Use chrome, firefox, or edge."
            );
        };
    }

    private static ChromeOptions chromeOptions(boolean headless) {
        ChromeOptions options = new ChromeOptions();

        if (headless) {
            options.addArguments("--headless=new");
        }

        return options;
    }

    private static FirefoxOptions firefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();

        if (headless) {
            options.addArguments("-headless");
        }

        return options;
    }

    private static EdgeOptions edgeOptions(boolean headless) {
        EdgeOptions options = new EdgeOptions();

        if (headless) {
            options.addArguments("--headless=new");
        }

        return options;
    }
}
