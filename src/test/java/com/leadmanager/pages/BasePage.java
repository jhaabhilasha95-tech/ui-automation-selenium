package com.leadmanager.pages;

import com.leadmanager.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BasePage {

    private static final Logger log = LoggerFactory.getLogger(BasePage.class);

    protected final WebDriver driver;
    protected final WaitUtils waitUtils;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    protected WebElement waitForVisible(WebElement element) {
        return waitUtils.waitForVisible(element);
    }

    protected WebElement waitForVisible(By locator) {
        return waitUtils.waitForVisible(locator);
    }

    protected void click(WebElement element) {
        waitUtils.waitForClickable(element).click();
        log.info("Clicked element: {}", element);
    }

    protected void type(WebElement element, String text) {
        WebElement resolved = waitUtils.waitForVisible(element);
        resolved.clear();
        resolved.sendKeys(text);
        log.info("Typed '{}' into element", text);
    }

    protected boolean isVisible(WebElement element) {
        return waitUtils.isVisible(element);
    }

    protected boolean isVisible(By locator) {
        return waitUtils.isVisible(locator);
    }

    protected void typeIfExists(WebElement element, String text) {
        if (text == null) return;
        try {
            WebElement resolved = waitUtils.waitForVisible(element);
            resolved.clear();
            resolved.sendKeys(text);
            log.info("Typed '{}' into element", text);
        } catch (Exception e) {
            log.warn("Skipped typing '{}' — element not interactable: {}", text, e.getMessage());
        }
    }

    protected static String xpathStringLiteral(String s) {
        if (s == null) {
            return "''";
        }
        if (!s.contains("'")) {
            return "'" + s + "'";
        }
        StringBuilder b = new StringBuilder("concat(");
        String[] parts = s.split("'", -1);
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                b.append(", \"'\", ");
            }
            b.append("'").append(parts[i]).append("'");
        }
        b.append(")");
        return b.toString();
    }
}
