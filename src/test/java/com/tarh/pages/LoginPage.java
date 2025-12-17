package com.tarh.pages;

import com.tarh.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Locators
    private final By nationalIdInput = By.cssSelector("input[placeholder='Enter your National ID']");
    private final By loginButton = By.cssSelector("button.metronic-btn");

    // OTP Locators (Assuming generic input for OTP as it appears after step 1)
    // Using XPath to be flexible if attributes are dynamic, looking for an input
    // that is likely the OTP field
    private final By otpInput = By.xpath(
            "//input[@data-index='0' or contains(@class, 'otp') or @type='text' and not(@placeholder='Enter your National ID')]");
    // Fallback or more specific if we knew exact Class. For now, trusting it's the
    // focused distinct input.

    private final By verifyButton = By
            .xpath("//button[contains(., 'Verify') or contains(., 'Confirm') or contains(., 'Login')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Enter National ID: {0}")
    public void enterNationalId(String nationalId) {
        type(nationalIdInput, nationalId, "National ID Field");
    }

    @Step("Click Login Button")
    public void clickLogin() {
        click(loginButton, "Login Button");
    }

    @Step("Enter OTP: {0}")
    public void enterOtp(String otp) {
        // Wait for ID input to potentially disappear or OTP to appear
        type(otpInput, otp, "OTP Field");
    }

    @Step("Click Verify Button")
    public void clickVerify() {
        click(verifyButton, "Verify/Submit Button");
    }
}
