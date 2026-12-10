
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

public class BasicCommands {

    @Test
    public void testBasicElementCommands() throws MalformedURLException {

        // Step 1 - Tell appium which phone and which app to use
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setApp("/Users/prathameshingale/Downloads/ApiDemos.apk");

        // Step2- Connect client to Appium server
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

        /* STEP 3 - Implicit Wait - Global timeout setting that tells the driver to keep searching
                    for a web element for up to a specified duration before failing with an error */
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // STEP 4 - Find the App element
        WebElement appOption = driver.findElement(AppiumBy.accessibilityId("App"));

        /* STEP 5 - Explicit Wait - Tells driver to pause and repeatedly check for a specific condition
                    to become true before moving on to the next step to a set maximum timeout */
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(appOption));

        /* STEP 6 - Check element states - isEnabled() - Checks whether an element is enabled
                    and can accept user interactions like (click,sendKeys). */
        boolean isAppOptionEnabled = appOption.isEnabled();

        // isDisplayed() - Checks whether an element is displayed on the screen.
        boolean isAppOptionDisplayed = appOption.isDisplayed();

        // isSelected() - Checks whether an element is selected. Commonly used for checkboxes and radio buttons.
        boolean isAppOptionSelected = appOption.isSelected();

        System.out.println("App option enabled: " + isAppOptionEnabled);
        System.out.println("App option displayed: " + isAppOptionDisplayed);
        System.out.println("App option selected: " + isAppOptionSelected);

        // STEP 7 - Click the App option
        appOption.click();

        // STEP 8 - Click the Search option
        WebElement searchOption = driver.findElement(AppiumBy.accessibilityId("Search"));
        searchOption.click();

        // STEP 9 - Click the Invoke Search option
        WebElement invokeSearchOption = driver.findElement(AppiumBy.accessibilityId("Invoke Search"));
        invokeSearchOption.click();

        // STEP 10 - Enter text using sendKeys() - sendKeys() - Enters text into an input field.
        WebElement querySearchField = driver.findElement(AppiumBy.id("io.appium.android.apis:id/txt_query_prefill"));
        querySearchField.sendKeys("Hello 123");

        // STEP 11 - Clear the entered text - clear() - Removes text from an editable input field.
        querySearchField.clear();

        // STEP 12 - Read text using getText() - getText() - Retrieves the text of an element.
        WebElement searchDescription = driver.findElement(AppiumBy.accessibilityId("This activity shows a few different ways to invoke search, and inserts context-specific data for use by the search activity."));

        String searchDescriptionText = searchDescription.getText();
        System.out.println("Search description: " + searchDescriptionText);
    }
}
