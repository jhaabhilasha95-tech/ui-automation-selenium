package com.leadmanager.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    private static final Logger log = LoggerFactory.getLogger(ScreenshotUtils.class);

    private static final String SCREENSHOT_DIR = System.getProperty("user.dir")
            + File.separator + "TestReport"
            + File.separator + "screenshots";

    private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotUtils() {}

    public static String captureAndSave(WebDriver driver, String testName) {
        try {
            new File(SCREENSHOT_DIR).mkdirs();

            String fileName  = sanitize(testName) + "_" + LocalDateTime.now().format(TIMESTAMP) + ".png";
            Path   destPath  = Paths.get(SCREENSHOT_DIR, fileName);

            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(destPath, bytes);

            String absolutePath = destPath.toAbsolutePath().toString();
            log.info("Screenshot saved: {}", absolutePath);
            return absolutePath;

        } catch (IOException e) {
            log.error("Failed to save screenshot for {}: {}", testName, e.getMessage());
            return null;
        }
    }

    private static String sanitize(String name) {
        return name.replaceAll("[^a-zA-Z0-9_\\-]", "_");
    }
}
