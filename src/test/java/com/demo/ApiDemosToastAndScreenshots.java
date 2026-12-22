package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class ApiDemosToastAndScreenshots {

    AndroidDriver driver;

    @BeforeMethod
    public void setup() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setApp("/Users/prathameshingale/Downloads/ApiDemos.apk");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    @Test(priority = 1)
    public void captureToastMessage() {

        driver.findElement(AppiumBy.accessibilityId("App")).click();
        driver.findElement(AppiumBy.accessibilityId("Notification")).click();
        driver.findElement(AppiumBy.accessibilityId("NotifyWithText")).click();
        driver.findElement(AppiumBy.accessibilityId("Show Short Notification")).click();

        // Toast is temporary, so capture it immediately after clicking the button.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.Toast[1]")));

        String toastText = toast.getAttribute("name");
        System.out.println("Captured toast message: " + toastText);

    }

    @Test(priority = 2)
    public void captureFullScreenAndElementScreenshots() throws Exception {

        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        driver.findElement(AppiumBy.accessibilityId("Gallery")).click();
        driver.findElement(AppiumBy.accessibilityId("1. Photos")).click();

        Thread.sleep(3000);

        File fullScreenImage = driver.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(fullScreenImage , new File("./screenshots/image1.png"));

        Thread.sleep(3000);

        WebElement firstGalleryImage = driver.findElement(AppiumBy.xpath("(//android.widget.ImageView)[1]"));
        File elementImage = firstGalleryImage.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(elementImage , new File("./screenshots/image2.png"));

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Appium session closed");
        }
    }
}

