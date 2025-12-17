package com.tarh.tests;

import com.tarh.base.BaseTest;
import com.tarh.pages.LoginPage;
import com.tarh.utils.Log;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Authentication")
@Feature("Login")
public class LoginTest extends BaseTest {

    @Test(description = "Verify valid login with National ID and OTP")
    @Story("User logs in with valid national ID and generic OTP")
    @Description("Test navigates to login page, enters ID, enters OTP, and verifies dashboard access.")
    @Severity(SeverityLevel.CRITICAL)
    public void testValidLogin() {
        Log.info("Starting testValidLogin...");
        LoginPage loginPage = new LoginPage(driver);

        // Step 1: ID
        loginPage.enterNationalId("7777777777");
        loginPage.clickLogin();

        // Step 2: OTP
        // Ensure we wait a bit or let the page object handle synchronization
        loginPage.enterOtp("123456");
        loginPage.clickVerify();

        // Step 3: Verification
        com.tarh.pages.DashboardPage dashboardPage = new com.tarh.pages.DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardLoaded(), "Dashboard did not load after login!");

        Log.info("Login successful and Dashboard verified.");
    }
}
