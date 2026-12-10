package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class SimpleTest {


    @Test
    public void simpleTest() throws MalformedURLException, InterruptedException {


        // Step 1 - Tell appium which phone and which app to use
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setApp("/Users/prathameshingale/Downloads/ApiDemos.apk");

        // Step2- Connect client to Appium server
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

        // Step 3 - Get the view button
        WebElement viewButton = driver.findElement(AppiumBy.accessibilityId("Views"));

        // Ste4 - Click on viewButton
        viewButton.click();

        Thread.sleep(2000);

    }
}