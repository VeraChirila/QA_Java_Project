package com.qa.framework.appium.config;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Objects;

public final class AppiumDriverFactory {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(AppiumDriverFactory.class);

    private static AppConfig activeApp;

    private static AndroidDriver driver;

    private AppiumDriverFactory() {
    }

    public static void startDriver(AppConfig app) throws MalformedURLException {
        if (driver != null) {
            throw new IllegalStateException(
                    "The Android driver has already been started"
            );
        }

        Objects.requireNonNull(app, "App configuration must not be null");
        LOGGER.info("Starting Android driver");

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(
                        System.getProperty(
                                "device.name",
                                "Samsung Galaxy S21"
                        )
                )
                .setAppPackage(app.packageName())
                .setAppActivity(app.activityName())
                .setAppWaitActivity("*")
                .setAppWaitDuration(Duration.ofSeconds(20))
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        options.setCapability(
                "appium:forceAppLaunch",
                true
        );

        options.setCapability(
                "appium:disableIdLocatorAutocompletion",
                true
        );

        options.setCapability(
                "appium:ignoreHiddenApiPolicyError",
                true
        );

        URL serverUrl = new URL(
                System.getProperty(
                        "appium.server.url",
                        "http://127.0.0.1:4723"
                )
        );

        LOGGER.info("Connecting to Appium server: {}", serverUrl);
        LOGGER.info("Application package: {}", app.packageName());

        driver = new AndroidDriver(serverUrl, options);
        activeApp = app;

        LOGGER.info(
                "Android driver started successfully for {}. Session ID: {}",
                app,
                driver.getSessionId()
        );
    }

    public static AndroidDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException(
                    "The Android driver has not been started"
            );
        }

        return driver;
    }

    public static void stopDriver() {
        if (driver == null) {
            LOGGER.info("Android driver is already stopped");
            return;
        }

        AndroidDriver currentDriver = driver;
        AppConfig currentApp = activeApp;

        try {
            if (currentApp != null) {
                LOGGER.info(
                        "Terminating application: {}",
                        currentApp.packageName()
                );
                currentDriver.terminateApp(currentApp.packageName());
            }
        } catch (Exception terminationError) {
            LOGGER.warn(
                    "Unable to terminate the application: {}",
                    terminationError.getMessage()
            );
        } finally {
            LOGGER.info("Closing Android driver session");
            try {
                currentDriver.quit();
            } finally {
                driver = null;
                activeApp = null;
                LOGGER.info("Android driver stopped");
            }
        }
    }
}
