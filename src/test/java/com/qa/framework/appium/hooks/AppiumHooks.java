package com.qa.framework.appium.hooks;

import com.qa.framework.appium.config.AppiumDriverFactory;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AppiumHooks {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(AppiumHooks.class);

    private static final DateTimeFormatter FILE_TIMESTAMP =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    @Before(order = 0)
    public void startApplication(Scenario scenario) {
        LOGGER.info("==================================================");
        LOGGER.info("Starting scenario: {}", scenario.getName());
        LOGGER.info("Scenario tags: {}", scenario.getSourceTagNames());
    }

    @After(order = 0)
    public void stopApplication(Scenario scenario) {
        try {
            LOGGER.info(
                    "Scenario completed with status: {}",
                    scenario.getStatus()
            );

            if (scenario.isFailed()) {
                LOGGER.error("Scenario failed: {}", scenario.getName());
                captureFailureScreenshot(scenario);
            }
        } finally {
            AppiumDriverFactory.stopDriver();

            LOGGER.info("Finished scenario: {}", scenario.getName());
            LOGGER.info("==================================================");
        }
    }

    private void captureFailureScreenshot(Scenario scenario) {
        try {
            AndroidDriver driver = AppiumDriverFactory.getDriver();

            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(
                    screenshot,
                    "image/png",
                    "Failure screenshot"
            );

            Path screenshotDirectory =
                    Path.of("target", "screenshots");

            Files.createDirectories(screenshotDirectory);

            String safeScenarioName = scenario.getName()
                    .replaceAll("[^a-zA-Z0-9.-]", "_");

            String timestamp =
                    LocalDateTime.now().format(FILE_TIMESTAMP);

            Path screenshotFile = screenshotDirectory.resolve(
                    timestamp + "-" + safeScenarioName + ".png"
            );

            Files.write(screenshotFile, screenshot);

            LOGGER.info(
                    "Failure screenshot saved to: {}",
                    screenshotFile.toAbsolutePath()
            );

            scenario.log(
                    "Failure screenshot saved to: "
                            + screenshotFile.toAbsolutePath()
            );
        } catch (Exception screenshotError) {
            LOGGER.error(
                    "Unable to capture failure screenshot",
                    screenshotError
            );

            scenario.log(
                    "Unable to capture failure screenshot: "
                            + screenshotError.getMessage()
            );
        }
    }
}
