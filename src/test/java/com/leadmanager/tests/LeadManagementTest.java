package com.leadmanager.tests;

import com.leadmanager.base.BaseTest;
import com.leadmanager.constants.LeadTestData;
import com.leadmanager.model.LeadData;
import com.leadmanager.utils.ConfigLoader;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LeadManagementTest extends BaseTest {

    @DataProvider(name = "validLeads")
    public Object[][] validLeads() {
        return new Object[][] {
                {
                    new LeadData(
                            LeadTestData.FIRST_NAME,
                            LeadTestData.LAST_NAME,
                            LeadTestData.EMAIL,
                            LeadTestData.PHONE,
                            LeadTestData.COMPANY,
                            LeadTestData.STATUS)
                },
                {
                    new LeadData(
                            "Bob",
                            "DataProvider",
                            "bob.dataprovider@example.com",
                            "+1-555-0101",
                            "TestNG Demo LLC",
                            "New")
                },
        };
    }

    @Test(
            dataProvider = "validLeads",
            description = "Verify admin logs in, creates a lead, and it appears on the leads list")
    public void verifyLoginCreateLeadAndListShowsLead(LeadData lead) {
        openLoginPage()
                .loginAs(ConfigLoader.get("admin.email"), ConfigLoader.get("admin.password"))
                .waitForPageLoad()
                .clickCreateLead()
                .waitForPageLoad()
                .fillAndSubmit(lead)
                .waitForPageLoad()
                .validateLeadIsVisible(lead.fullName());
    }
}
