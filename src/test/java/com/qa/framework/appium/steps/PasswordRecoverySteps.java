package com.qa.framework.appium.steps;

import com.qa.framework.appium.config.AppiumDriverFactory;
import com.qa.framework.appium.pages.LoginPage;
import com.qa.framework.appium.pages.PasswordRecoveryPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PasswordRecoverySteps {
    private PasswordRecoveryPage recoveryPage;

    @When("the user opens password recovery")
    public void theUserOpensPasswordRecovery() {
        recoveryPage = new LoginPage(
                AppiumDriverFactory.getDriver()
        ).openPasswordRecovery()
                .waitUntilLoaded();

        assertTrue(
                recoveryPage.isUsernameInputDisplayed(),
                "The phone number or email input is not displayed"
        );

        assertTrue(
                recoveryPage.isRestoreButtonDisplayed(),
                "The password recovery button is not displayed"
        );
    }

    @When("the user submits password recovery with an empty username")
    public void theUserSubmitsAnEmptyUsername() {
        recoveryPage.submitWithEmptyUsername();
    }

    @Then("the validation message {string} is displayed")
    public void theValidationMessageIsDisplayed(
            String expectedMessage
    ) {
        assertEquals(
                expectedMessage,
                recoveryPage.getUsernameErrorMessage(),
                "An unexpected validation message is displayed"
        );
    }
}
