package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class MobileControls {


    @Test
    public void testMobileControls() throws MalformedURLException {

        // Step 1 - Tell appium which phone and which app to use
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setApp("/Users/prathameshingale/Downloads/ApiDemos.apk");

        // Step2- Connect client to Appium server
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Step 3 - Navigate to Light theme screen
        WebElement viewsButton = driver.findElement(AppiumBy.accessibilityId("Views"));
        viewsButton.click();

        WebElement controlButton = driver.findElement(AppiumBy.accessibilityId("Controls"));
        controlButton.click();

        WebElement lightThemeOption = driver.findElement(AppiumBy.accessibilityId("1. Light Theme"));
        lightThemeOption.click();


        // Step 4 - Check enabled and Disabled buttons
       WebElement enabledSaveButton = driver.findElement(AppiumBy.id("io.appium.android.apis:id/button"));
       WebElement disabledSaveButton = driver.findElement(AppiumBy.id("io.appium.android.apis:id/button_disabled"));

       boolean isFirstSaveButtonEnabled = enabledSaveButton.isEnabled();
       boolean isSecondSaveButtonEnabled = disabledSaveButton.isEnabled();

       System.out.println(isFirstSaveButtonEnabled);
       System.out.println(isSecondSaveButtonEnabled);

       // Step 5 - Check box handling

        WebElement checkboxOne = driver.findElement(AppiumBy.accessibilityId("Checkbox 1"));
        WebElement checkboxTwo = driver.findElement(AppiumBy.accessibilityId("Checkbox 2"));
        checkboxTwo.click();

        String beforeClick = checkboxOne.getAttribute("checked");

        checkboxOne.click();
        String afterClick = checkboxOne.getAttribute("checked");


        System.out.println(beforeClick);
        System.out.println(afterClick);

        // Radio Button handling
        WebElement radioButtonTwo = driver.findElement(AppiumBy.accessibilityId("RadioButton 2"));

        String before = radioButtonTwo.getAttribute("checked");
        radioButtonTwo.click();
        String after = radioButtonTwo.getAttribute("checked");;

        System.out.println(before);
        System.out.println(after);

        // Switch handling

        WebElement switchOne = driver.findElement(AppiumBy.id("io.appium.android.apis:id/toggle1"));

        String beforeSwitchingOn = switchOne.getText();
        switchOne.click();
        String afterSwitchingOn = switchOne.getText();

        System.out.println(beforeSwitchingOn);
        System.out.println(afterSwitchingOn);

        // Dropdown handling

        WebElement dropdown = driver.findElement(AppiumBy.id("io.appium.android.apis:id/spinner1"));
        dropdown.click();

        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));

        WebElement earthOption = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Earth\")"));
        wait.until(ExpectedConditions.elementToBeClickable(earthOption));
        earthOption.click();

        // Quit the session
        driver.quit();
    }
}
