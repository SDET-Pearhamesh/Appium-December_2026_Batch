
package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Set;

public class NativeToWebTest {

    AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {

        // Configure the Android device and API Demos application.
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setApp("/Users/prathameshingale/Downloads/ApiDemos.apk");

        // Create an Appium session.
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

        // Wait up to 10 seconds when locating elements.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void verifyNativeToWebViewSwitching() throws InterruptedException {

        // STEP 1: Open the Views section.
        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        // Save the current native context.
        String nativeContext = driver.getContext();

        // STEP 2: Scroll to WebView and open it.
        String scrollToWebView = "new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().text(\"WebView\"));";

        WebElement webViewOption = driver.findElement(AppiumBy.androidUIAutomator(scrollToWebView));
        webViewOption.click();

        // STEP 3: Get available contexts and switch to WEBVIEW.
        Set<String> availableContexts = driver.getContextHandles();

        for (String context : availableContexts) {

            System.out.println("Available context: " + context);

            if (context.contains("WEBVIEW")) {
                driver.context(context);
                break;
            }
        }

        Thread.sleep(3000);

        // STEP 4: Locate and click an HTML link.
        WebElement webLink = driver.findElement(By.xpath("//*[contains(text(),'i am a link')]"));
        webLink.click();

        Thread.sleep(2000);

        // STEP 5: Print the current context.
        String webContext = driver.getContext();
        System.out.println("Current context: " + webContext);

        Thread.sleep(3000);

        // STEP 6: Navigate back using the Android Back key.
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        Thread.sleep(3000);

        // STEP 7: Switch back to native Android automation.
        driver.context(nativeContext);

        // STEP 8: Scroll to WebView and open it again.
        String scrollToWebViewAgain = "new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().text(\"WebView\"));";

        WebElement webViewOptionAgain = driver.findElement(AppiumBy.androidUIAutomator(scrollToWebViewAgain));
        webViewOptionAgain.click();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        // Close the Appium session after the test.
        if (driver != null) {
            driver.quit();
        }
    }
}
