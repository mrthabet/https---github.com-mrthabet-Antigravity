package com.tarh.pages;

import com.tarh.base.BasePage;
import com.tarh.utils.Log;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    // Locators - using generic strategy for now
    private final By dashboardHeader = By
            .xpath("//h1[contains(text(), 'Dashboard') or contains(text(), 'Overview') or contains(text(), 'Home')]");
    // Alternative: Check if URL no longer contains "login"

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    @Step("Verify Dashboard is Loaded")
    public boolean isDashboardLoaded() {
        Log.info("Verifying Dashboard is loaded...");
        // Check URL first as a fast check
        if (!driver.getCurrentUrl().contains("login")) {
            Log.info("URL verification passed: " + driver.getCurrentUrl());
            return true;
        }

        // Check element
        return isDisplayed(dashboardHeader);
    }
}
