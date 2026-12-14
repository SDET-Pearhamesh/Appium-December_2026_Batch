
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

        // Step 1 - Tell Appium which phone and which app to use
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setApp("/Users/prathameshingale/Downloads/ApiDemos.apk");

        // Step 2 - Connect client to Appium Server
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

        // Implicit wait - Wait up to 10 seconds while locating elements
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        // Step 3 - Navigate to Views -> Controls -> 1. Light Theme

        WebElement viewsButton = driver.findElement(AppiumBy.accessibilityId("Views"));
        viewsButton.click();

        WebElement controlsButton = driver.findElement(AppiumBy.accessibilityId("Controls"));
        controlsButton.click();

        WebElement lightThemeOption = driver.findElement(AppiumBy.accessibilityId("1. Light Theme"));
        lightThemeOption.click();


        // Step 4 - Check enabled and disabled buttons

        // Locate both Save buttons
        WebElement enabledSaveButton = driver.findElement(AppiumBy.id("io.appium.android.apis:id/button"));
        WebElement disabledSaveButton = driver.findElement(AppiumBy.id("io.appium.android.apis:id/button_disabled"));
        // isEnabled() checks whether the element is enabled
        boolean isFirstSaveButtonEnabled = enabledSaveButton.isEnabled();
        boolean isSecondSaveButtonEnabled = disabledSaveButton.isEnabled();
        // Print both button states
        System.out.println("First Save button enabled: " + isFirstSaveButtonEnabled);
        System.out.println("Second Save button enabled: " + isSecondSaveButtonEnabled);


        // Checkbox handling

        // Locate Checkbox 1 and Checkbox 2
        WebElement checkboxOne = driver.findElement(AppiumBy.accessibilityId("Checkbox 1"));
        WebElement checkboxTwo = driver.findElement(AppiumBy.accessibilityId("Checkbox 2"));
        // Select Checkbox 2
        checkboxTwo.click();
        // Read Checkbox 1's checked state before clicking
        String checkboxOneStatusBefore = checkboxOne.getAttribute("checked");
        // Click Checkbox 1 to change its checked state
        checkboxOne.click();
        // Read Checkbox 1's checked state after clicking
        String checkboxOneStatusAfter = checkboxOne.getAttribute("checked");
        // Print the states before and after clicking
        System.out.println("Checkbox 1 before clicking: " + checkboxOneStatusBefore);
        System.out.println("Checkbox 1 after clicking: " + checkboxOneStatusAfter);


        // Radio button handling

        // Locate RadioButton 2
        WebElement radioButtonTwo = driver.findElement(AppiumBy.accessibilityId("RadioButton 2"));
        // Read the radio button's checked state before clicking
        String radioButtonStatusBefore = radioButtonTwo.getAttribute("checked");
        // Select RadioButton 2
        radioButtonTwo.click();
        // Read the radio button's checked state after clicking
        String radioButtonStatusAfter = radioButtonTwo.getAttribute("checked");
        // Print both states
        System.out.println("RadioButton 2 before clicking: " + radioButtonStatusBefore);
        System.out.println("RadioButton 2 after clicking: " + radioButtonStatusAfter);


        // Switch / Toggle button handling

        // Locate the first toggle button
        WebElement firstToggleButton = driver.findElement(AppiumBy.id("io.appium.android.apis:id/toggle1"));
        // Read the current ON/OFF text
        String toggleTextBefore = firstToggleButton.getText();
        // Click the toggle to change its state
        firstToggleButton.click();
        // Read the updated ON/OFF text
        String toggleTextAfter = firstToggleButton.getText();
        // Print the toggle state before and after clicking
        System.out.println("Toggle before clicking: " + toggleTextBefore);
        System.out.println("Toggle after clicking: " + toggleTextAfter);


        // Dropdown handling

        // Locate the Android dropdown (Spinner)
        WebElement planetDropdown = driver.findElement(AppiumBy.id("io.appium.android.apis:id/spinner1"));
        // Open the dropdown to display available options
        planetDropdown.click();
        // Create an explicit wait with a maximum timeout of 10 seconds
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Locate Earth from the dropdown options
        WebElement earthOption = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Earth\")"));
        // Wait until Earth is visible and enabled for clicking
        wait.until(ExpectedConditions.elementToBeClickable(earthOption));
        // Select Earth
        earthOption.click();
        System.out.println("Selected dropdown option: Earth");


        // Close the Appium session
        driver.quit();

    }
}
