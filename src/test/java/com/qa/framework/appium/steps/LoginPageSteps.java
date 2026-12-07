package com.qa.framework.appium.steps;


import com.qa.framework.appium.config.AppiumDriverFactory;
import com.qa.framework.appium.pages.LoginPage;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginPageSteps {

    private LoginPage loginPage() {
        return new LoginPage(AppiumDriverFactory.getDriver());
    }

    @Then("the phone number or email input is displayed")
    public void theLoginInputIsDisplayed() {
        assertTrue(
                loginPage().isLoginInputDisplayed(),
                "The phone number or email input is not displayed"
        );
    }

    @Then("the password input is displayed")
    public void thePasswordInputIsDisplayed() {
        assertTrue(
                loginPage().isPasswordInputDisplayed(),
                "The password input is not displayed"
        );
    }

    @Then("the login button is displayed")
    public void theLoginButtonIsDisplayed() {
        assertTrue(
                loginPage().isLoginButtonDisplayed(),
                "The login button is not displayed"
        );
    }

    @Then("the registration button is displayed")
    public void theRegistrationButtonIsDisplayed() {
        assertTrue(
                loginPage().isCreateAccountButtonDisplayed(),
                "The registration button is not displayed"
        );
    }

    @Then("the password recovery link is displayed")
    public void thePasswordRecoveryLinkIsDisplayed() {
        assertTrue(
                loginPage().isForgotPasswordButtonDisplayed(),
                "The password recovery link is not displayed"
        );
    }

    @Then("the terms and conditions link is displayed")
    public void theTermsAndConditionsLinkIsDisplayed() {
        assertTrue(
                loginPage().isTermsAndConditionsDisplayed(),
                "The terms and conditions link is not displayed"
        );
    }
}
