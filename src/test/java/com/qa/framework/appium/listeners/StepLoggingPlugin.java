package com.qa.framework.appium.listeners;

import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StepLoggingPlugin implements ConcurrentEventListener {
    private static final Logger LOGGER =
            LoggerFactory.getLogger(StepLoggingPlugin.class);

    @Override
    public void setEventPublisher(
            EventPublisher publisher
    ) {
        publisher.registerHandlerFor(
                TestStepStarted.class,
                this::logStepStarted
        );

        publisher.registerHandlerFor(
                TestStepFinished.class,
                this::logStepFinished
        );
    }

    private void logStepStarted(
            TestStepStarted event
    ) {
        TestStep testStep = event.getTestStep();

        if (testStep instanceof PickleStepTestStep cucumberStep) {
            String keyword =
                    cucumberStep.getStep().getKeyword();

            String text =
                    cucumberStep.getStep().getText();

            LOGGER.info(
                    "STEP STARTED: {}{}",
                    keyword,
                    text
            );
        }
    }

    private void logStepFinished(
            TestStepFinished event
    ) {
        TestStep testStep = event.getTestStep();

        if (!(testStep instanceof PickleStepTestStep cucumberStep)) {
            return;
        }

        String keyword =
                cucumberStep.getStep().getKeyword();

        String text =
                cucumberStep.getStep().getText();

        Status status =
                event.getResult().getStatus();

        if (status == Status.PASSED) {
            LOGGER.info(
                    "STEP PASSED: {}{}",
                    keyword,
                    text
            );
            return;
        }

        if (status == Status.SKIPPED) {
            LOGGER.warn(
                    "STEP SKIPPED: {}{}",
                    keyword,
                    text
            );
            return;
        }

        Throwable error =
                event.getResult().getError();

        if (error == null) {
            LOGGER.error(
                    "STEP {}: {}{}",
                    status,
                    keyword,
                    text
            );
        } else {
            LOGGER.error(
                    "STEP {}: {}{}. Reason: {}",
                    status,
                    keyword,
                    text,
                    error.getMessage(),
                    error
            );
        }
    }
}
