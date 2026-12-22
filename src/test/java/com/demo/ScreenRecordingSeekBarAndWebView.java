
package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Base64;
import java.util.Map;
import java.util.Set;

public class ScreenRecordingSeekBarAndWebView {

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
    public void recordAndroidScreen() throws Exception {

        // Start recording the emulator screen.
        driver.startRecordingScreen();
        System.out.println("Screen recording started");

        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        driver.findElement(AppiumBy.accessibilityId("Gallery")).click();
        driver.findElement(AppiumBy.accessibilityId("1. Photos")).click();

        Thread.sleep(3000);

        // Stop recording and receive the video as Base64 text.
        String recordedVideo = driver.stopRecordingScreen();

        // Decode the video and save it as an MP4 file.
        byte[] videoBytes = Base64.getDecoder().decode(recordedVideo);

        Path recordingFolder = Path.of("./recordings");
        Files.createDirectories(recordingFolder);

        Path videoPath = recordingFolder.resolve("Day13_ScreenRecording.mp4");
        Files.write(videoPath, videoBytes);

        System.out.println("Recording saved at: " + videoPath.toAbsolutePath());
    }

    @Test(priority = 2)
    public void handleSeekBarSlider() {

        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"Seek Bar\"))"
        )).click();

        WebElement seekBar = driver.findElement(AppiumBy.className("android.widget.SeekBar"));

        Rectangle rect = seekBar.getRect();

        System.out.println("SeekBar X position: " + rect.getX());
        System.out.println("SeekBar Y position: " + rect.getY());
        System.out.println("SeekBar width: " + rect.getWidth() + " pixels");
        System.out.println("SeekBar height: " + rect.getHeight() + " pixels");

        // Calculate a target coordinate at 75% of the element's width.
        int endX = rect.getX() + (int) (rect.getWidth() * 0.75);
        int endY = rect.getY() + rect.getHeight() / 2;

        driver.executeScript("mobile: dragGesture", Map.of(
                "elementId", ((RemoteWebElement) seekBar).getId(),
                "endX", endX,
                "endY", endY,
                "speed", 500
        ));

        System.out.println("Drag target X: " + endX);
        System.out.println("Drag target Y: " + endY);
        System.out.println("SeekBar drag completed");
    }

    @Test(priority = 3)
    public void handleNativeAndWebViewContexts() throws Exception {

        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        // Find the WebView example in API Demos.
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"WebView\"))"
        )).click();

        Thread.sleep(3000);

        System.out.println("Current context: " + driver.getContext());

        // Find all contexts available to Appium.
        Set<String> contexts = driver.getContextHandles();

        for (String contextName : contexts) {
            System.out.println("Available context: " + contextName);
        }

        // Switch to WEBVIEW only if it is available.
        String webViewContext = null;

        for (String contextName : contexts) {
            if (contextName.startsWith("WEBVIEW")) {
                webViewContext = contextName;
                break;
            }
        }

        if (webViewContext != null) {

            driver.context(webViewContext);
            System.out.println("Switched to: " + driver.getContext());

            // HTML elements are located with Selenium web locators.
            WebElement webPage = driver.findElement(By.tagName("body"));
            System.out.println("WebView text: " + webPage.getText());

            // Return to Android native automation.
            driver.context("NATIVE_APP");
            System.out.println("Returned to: " + driver.getContext());

        } else {
            System.out.println("No debuggable WEBVIEW context found");
            System.out.println("Remaining in: " + driver.getContext());
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("Appium session closed");
        }
    }
}
