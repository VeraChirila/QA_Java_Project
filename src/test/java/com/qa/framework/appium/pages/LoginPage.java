package com.qa.framework.appium.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By loginInput =
            AppiumBy.id("login_input");

    private final By passwordInput =
            AppiumBy.id("password_input");

    private final By loginButton =
            AppiumBy.id("login_button");

    private final By createAccountButton =
            AppiumBy.id("create_account_button");

    private final By forgotPasswordButton =
            AppiumBy.id("forgot_password_button");

    private final By termsAndConditionsButton =
            AppiumBy.id("terms_and_conditions_button");

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    public LoginPage waitUntilLoaded() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginInput)
        );
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordInput)
        );
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginButton)
        );

        return this;
    }

    public boolean isLoginInputDisplayed() {
        return findVisible(loginInput).isDisplayed();
    }

    public boolean isPasswordInputDisplayed() {
        return findVisible(passwordInput).isDisplayed();
    }

    public boolean isLoginButtonDisplayed() {
        return findVisible(loginButton).isDisplayed();
    }

    public boolean isCreateAccountButtonDisplayed() {
        return findVisible(createAccountButton).isDisplayed();
    }

    public boolean isForgotPasswordButtonDisplayed() {
        return findVisible(forgotPasswordButton).isDisplayed();
    }

    public boolean isTermsAndConditionsDisplayed() {
        return findVisible(termsAndConditionsButton).isDisplayed();
    }

    public PasswordRecoveryPage openPasswordRecovery() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        forgotPasswordButton
                )
        ).click();

        return new PasswordRecoveryPage(driver);
    }

    private WebElement findVisible(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }
}
