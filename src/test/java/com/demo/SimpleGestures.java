package com.demo;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class SimpleGestures {

    AndroidDriver driver;

    @BeforeTest
    public void setup() throws MalformedURLException {

        // Step 1 - Tell Appium which phone and which app to use
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setApp("/Users/prathameshingale/Downloads/ApiDemos.apk");

        // Step 2 - Connect the client to the Appium Server
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @Test
    public void scrollGestures() {

        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        // UiScrollable searches within a scrollable list until WebView appears.
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"WebView\"));";
        WebElement webViewOption = driver.findElement(AppiumBy.androidUIAutomator(scrollCommand));
        webViewOption.click();
    }


    @Test
    public void doubleClick() {

        driver.findElement(AppiumBy.accessibilityId("Text")).click();
        driver.findElement(AppiumBy.accessibilityId("LogTextBox")).click();

        WebElement addButton = driver.findElement(AppiumBy.accessibilityId("Add"));

        // The mobile gesture needs the element's internal remote reference ID.
        String addButtonElementId = ((RemoteWebElement) addButton).getId();

        // Pass the target ID as a key-value argument to Appium's double-tap gesture.
        driver.executeScript("mobile: doubleClickGesture", ImmutableMap.of("elementId", addButtonElementId));

        WebElement logTextElement = driver.findElement(AppiumBy.id("io.appium.android.apis:id/text"));
        String actualText = logTextElement.getText();
        System.out.println("Log text after double tap: " + actualText);
    }


    @AfterTest(alwaysRun = true)
    public void tearDown() {
        // End the session only if the driver reference was initialized.
        if (driver != null) {
            driver.quit();
        }
    }
}
