package com.qa.framework.appium.config;

import java.util.Locale;

public enum AppConfig {
    MOLDCELL(
            "md.moldcell.selfservice",
            ".screens.splash.SplashActivity"
    ),
    FLYUGER(
            "replace.with.flyuger.package",
            "replace.with.flyuger.LaunchActivity"
    );

    private final String packageName;
    private final String activityName;

    AppConfig(String packageName, String activityName) {
        this.packageName = packageName;
        this.activityName = activityName;
    }

    public String packageName() {
        return packageName;
    }

    public String activityName() {
        return activityName;
    }

    public static AppConfig fromName(String name) {
        try {
            return valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException(
                    "Unknown app '" + name + "'. Use moldcell or flyuger.",
                    exception
            );
        }
    }
}