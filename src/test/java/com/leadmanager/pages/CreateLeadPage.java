package com.leadmanager.pages;

import com.leadmanager.model.LeadData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class CreateLeadPage extends BasePage {

    private static final Logger log = LoggerFactory.getLogger(CreateLeadPage.class);

    @FindBy(xpath = "//div[@role='dialog']//label[normalize-space()='Name' or normalize-space()='Name *']/..//input")
    private WebElement ip_name;

    @FindBy(xpath = "//div[@role='dialog']//input[@type='email']")
    private WebElement ip_email;

    @FindBy(xpath = "//div[@role='dialog']//label[normalize-space()='Phone' or normalize-space()='Phone *']/..//input")
    private WebElement ip_phone;

    @FindBy(xpath = "//div[@role='dialog']//label[normalize-space()='Company' or normalize-space()='Company *']/..//input")
    private WebElement ip_company;

    @FindBy(xpath = "//div[@role='dialog']//label[contains(normalize-space(),'Status')]/..//button[@role='combobox']")
    private WebElement dd_status;

    @FindBy(xpath = "//div[@role='dialog']//button[@type='submit' or contains(normalize-space(),'Save') or contains(normalize-space(),'Add') or contains(normalize-space(),'Create')]")
    private WebElement btn_submit;

    private static final String FORM_LOAD_ASSERT_MSG =
            "Create Lead modal did not load — Name input not visible";

    public CreateLeadPage(WebDriver driver) {
        super(driver);
    }

    public CreateLeadPage waitForPageLoad() {
        Assert.assertTrue(isVisible(ip_name), FORM_LOAD_ASSERT_MSG);
        log.info("Create Lead modal loaded");
        return this;
    }

    public LeadsListPage fillAndSubmit(LeadData lead) {
        log.info("Filling create lead form for: {}", lead.fullName());
        type(ip_name,  lead.fullName());
        type(ip_email, lead.email);
        typeIfExists(ip_phone,   lead.phone);
        typeIfExists(ip_company, lead.company);
        clickStatusOption(lead.status);
        click(btn_submit);
        log.info("Create Lead form submitted");
        return new LeadsListPage(driver);
    }

    private void clickStatusOption(String status) {
        if (status == null) return;
        try {
            click(dd_status);
            String lit = xpathStringLiteral(status);
            WebElement option = waitForVisible(
                    By.xpath("//div[@role='option' or @role='listbox']//span[normalize-space()=" + lit + "]"
                             + " | //div[@role='option'][normalize-space()=" + lit + "]"));
            option.click();
            log.info("Selected status: {}", status);
        } catch (Exception e) {
            log.warn("Skipped status selection '{}': {}", status, e.getMessage());
        }
    }
}
