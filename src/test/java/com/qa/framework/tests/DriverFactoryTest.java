package com.qa.framework.tests;

import com.qa.framework.factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DriverFactoryTest {

    @Test
    public void shouldLaunchChromeAndOpenWebsite() {
        try {
            WebDriver driver = DriverFactory.getDriver();

            driver.get("https://automationexercise.com/");

            Assert.assertTrue(
                    driver.getTitle().contains("Automation Exercise"),
                    "Website title is incorrect"
            );

        } finally {
            DriverFactory.quitDriver();
        }
    }
}
