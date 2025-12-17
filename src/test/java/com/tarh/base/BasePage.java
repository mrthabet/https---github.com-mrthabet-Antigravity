package com.tarh.base;

import com.tarh.utils.Log;
import com.tarh.utils.Waits;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Clicking on: {1}")
    protected void click(By locator, String elementName) {
        Log.info("Clicking on: " + elementName);
        Waits.elementToBeClickable(driver, locator).click();
    }

    @Step("Typing '{1}' into: {2}")
    protected void type(By locator, String text, String elementName) {
        Log.info("Typing '" + text + "' into: " + elementName);
        WebElement element = Waits.visibilityOfElement(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    @Step("Checking display status of generic locator")
    protected boolean isDisplayed(By locator) {
        try {
            return Waits.visibilityOfElement(driver, locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
