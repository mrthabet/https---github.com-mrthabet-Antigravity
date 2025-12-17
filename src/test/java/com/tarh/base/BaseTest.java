package com.tarh.base;

import com.tarh.utils.Log;
import com.tarh.utils.ScreenshotManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.io.ByteArrayInputStream;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    private static final String APP_URL = "https://tarh-test.vercel.app/company/login";

    @BeforeMethod
    public void setUp() {
        Log.info("Initializing WebDriver...");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications"); // Handle notification popups
        options.addArguments("--start-maximized");
        // options.addArguments("--headless=new"); // Uncomment if headless is desired

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // Low implicit wait

        Log.info("Navigating to: " + APP_URL);
        driver.get(APP_URL);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            Log.error("Test Failed: " + result.getName());

            // Capture file screenshot (local)
            ScreenshotManager.captureScreenshot(driver, result.getName());

            // Attach to Allure Report
            if (driver != null) {
                Allure.addAttachment(result.getName() + "_Failure_Screenshot",
                        new ByteArrayInputStream(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES)));
            }
        } else {
            Log.info("Test Passed: " + result.getName());
        }

        if (driver != null) {
            Log.info("Quitting WebDriver...");
            driver.quit();
        }
    }
}
