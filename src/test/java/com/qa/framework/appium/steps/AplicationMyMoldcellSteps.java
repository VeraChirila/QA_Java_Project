package com.qa.framework.appium.steps;

import com.qa.framework.appium.config.AppConfig;
import com.qa.framework.appium.config.AppiumDriverFactory;
import com.qa.framework.appium.pages.LoginPage;
import io.cucumber.java.en.Given;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;

public class AplicationMyMoldcellSteps {
    private static final Logger LOGGER =
            LoggerFactory.getLogger(AplicationMyMoldcellSteps.class);

    @Given("the user is on the {string} app login screen")
    public void theUserIsOnTheAppLoginScreen(String appName)
        throws MalformedURLException {
            AppConfig app = AppConfig.fromName(appName);
            AppiumDriverFactory.startDriver(app);

            new LoginPage(AppiumDriverFactory.getDriver())
                    .waitUntilLoaded();

        LOGGER.info("The login screen is displayed");
    }
}
