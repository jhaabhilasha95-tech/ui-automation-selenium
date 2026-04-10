package com.leadmanager.tests;

import com.leadmanager.base.BaseTest;
import com.leadmanager.constants.LeadTestData;
import com.leadmanager.model.LeadData;
import com.leadmanager.utils.ConfigLoader;
import org.testng.annotations.Test;

public class LeadManagementTest extends BaseTest {

    @Test(description = "Verify admin logs in, creates a lead, and it appears on the leads list")
    public void verifyLoginCreateLeadAndListShowsLead() {
        LeadData lead = new LeadData(
                LeadTestData.FIRST_NAME,
                LeadTestData.LAST_NAME,
                LeadTestData.EMAIL,
                LeadTestData.PHONE,
                LeadTestData.COMPANY,
                LeadTestData.STATUS);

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
