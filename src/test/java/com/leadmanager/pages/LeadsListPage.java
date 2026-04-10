package com.leadmanager.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class LeadsListPage extends BasePage {

    private static final Logger log = LoggerFactory.getLogger(LeadsListPage.class);

    @FindBy(xpath = "//*[self::h1 or self::h2][contains(normalize-space(),'Lead') or contains(normalize-space(),'Dashboard')]")
    private WebElement tv_pageHeading;

    @FindBy(xpath = "//button[contains(normalize-space(),'New Lead') or contains(normalize-space(),'Add Lead') or contains(normalize-space(),'Create Lead')]")
    private WebElement btn_createLead;

    public LeadsListPage(WebDriver driver) {
        super(driver);
    }


    public LeadsListPage waitForPageLoad() {
        waitForVisible(tv_pageHeading);
        log.info("Leads list page loaded");
        return this;
    }


    public CreateLeadPage clickCreateLead() {
        click(btn_createLead);
        log.info("Clicked Create Lead button");
        return new CreateLeadPage(driver);
    }


    public LeadsListPage validateLeadIsVisible(String leadName) {
        String literal = xpathStringLiteral(leadName);
        Assert.assertTrue(
                isVisible(By.xpath("//*[contains(normalize-space()," + literal + ")]")),
                "Expected lead '" + leadName + "' to appear in the leads list");
        log.info("Lead '{}' is visible in the list", leadName);
        return this;
    }
}
