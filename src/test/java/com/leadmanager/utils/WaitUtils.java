package com.leadmanager.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private final FluentWait<WebDriver> wait;

    public WaitUtils(WebDriver driver) {
        int seconds = Integer.parseInt(ConfigLoader.get("explicit.wait.seconds"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .ignoring(StaleElementReferenceException.class);
    }

    public WebElement waitForVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public boolean isVisible(WebElement element) {
        return visibleOrFalse(ExpectedConditions.visibilityOf(element));
    }

    public boolean isVisible(By locator) {
        return visibleOrFalse(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private boolean visibleOrFalse(ExpectedCondition<WebElement> condition) {
        try {
            return wait.until(condition) != null;
        } catch (Exception e) {
            return false;
        }
    }
}
