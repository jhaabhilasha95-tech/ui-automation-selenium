package com.leadmanager.pages;

import com.leadmanager.utils.ConfigLoader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginPage extends BasePage {

    private static final Logger log = LoggerFactory.getLogger(LoginPage.class);

    @FindBy(css = "input[type='email']")
    private WebElement ip_email;

    @FindBy(css = "input[type='password']")
    private WebElement ip_password;

    @FindBy(xpath = "//button[normalize-space()='Sign in']")
    private WebElement btn_signIn;

    private static final String LOGIN_PATH = "/login";


    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(ConfigLoader.get("base.url") + LOGIN_PATH);
        waitForVisible(ip_email);
        log.info("Login page loaded");
        return this;
    }

    public LeadsListPage loginAs(String email, String password) {
        log.info("Logging in as: {}", email);
        type(ip_email, email);
        type(ip_password, password);
        click(btn_signIn);
        return new LeadsListPage(driver);
    }
}
