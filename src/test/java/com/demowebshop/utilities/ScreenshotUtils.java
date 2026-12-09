
package com.demowebshop.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.io.IOException;

public class ScreenshotUtils {

    public static byte[] captureScreenshot(
            WebDriver driver) {

        return ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BYTES);
    }

    public static void saveScreenshot(
            byte[] screenshot,
            String scenarioName) throws IOException {

        Path directory =
                Paths.get("target/screenshots");

        Files.createDirectories(directory);

        String fileName =
                scenarioName.replaceAll(
                        "[^a-zA-Z0-9-_]", "_"
                )
                        + "_" + System.currentTimeMillis()
                        + ".png";

        Path filePath = directory.resolve(fileName);

        Files.write(filePath, screenshot);

        System.out.println(
                "Screenshot saved: " + filePath
        );
    }
}
