package utils;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.Objects;

public final class FluentWaitFactory {
    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    private static final Duration POLLING_INTERVAL = Duration.ofMillis(200);

    private FluentWaitFactory() {
    }

    public static FluentWait<WebDriver> forDriver(WebDriver driver) {
        return new FluentWait<>(Objects.requireNonNull(driver, "driver"))
                .withTimeout(TIMEOUT)
                .pollingEvery(POLLING_INTERVAL)
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                ;
    }
}
