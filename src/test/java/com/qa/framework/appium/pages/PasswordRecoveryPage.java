package com.qa.framework.appium.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PasswordRecoveryPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By usernameInput =
            AppiumBy.id("username_login_input");

    private final By restoreButton =
            AppiumBy.id("username_confirm_button");

    private final By usernameErrorMessage =
            AppiumBy.id("forgot_username_login_error_message");

    public PasswordRecoveryPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    public PasswordRecoveryPage waitUntilLoaded() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameInput)
        );
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(restoreButton)
        );

        return this;
    }

    public PasswordRecoveryPage submitWithEmptyUsername() {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameInput)
        );

        if (!input.getText().isEmpty()) {
            input.clear();
        }

        hideKeyboardIfVisible();

        wait.until(
                ExpectedConditions.elementToBeClickable(restoreButton)
        ).click();

        return this;
    }

    public String getUsernameErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        usernameErrorMessage
                )
        ).getText();
    }

    public boolean isUsernameInputDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameInput)
        ).isDisplayed();
    }

    public boolean isRestoreButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(restoreButton)
        ).isDisplayed();
    }

    private void hideKeyboardIfVisible() {
        try {
            driver.hideKeyboard();
        } catch (WebDriverException ignored) {
            // The keyboard is already hidden.
        }
    }
}
