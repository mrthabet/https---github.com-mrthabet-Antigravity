package com.tarh.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotManager {
    
    public static void captureScreenshot(WebDriver driver, String screenshotName) {
        if (driver == null) {
            Log.error("Driver is null, cannot capture screenshot.");
            return;
        }

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String finalName = screenshotName + "_" + timestamp + ".png";
            
            File destination = new File("screenshots/" + finalName);
            FileUtils.copyFile(source, destination);
            
            Log.info("Screenshot captured: " + destination.getAbsolutePath());
        } catch (IOException e) {
            Log.error("Failed to capture screenshot: " + e.getMessage());
        }
    }
}
