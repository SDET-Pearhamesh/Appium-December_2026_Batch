package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

public class PhoneButtonsAndKeyboardControl {


    AndroidDriver driver;
    private static final String API_DEMOS_PACKAGE = "io.appium.android.apis";
    private static final String MAPS_PACKAGE = "com.google.android.apps.maps";

    @BeforeMethod
    public void setup() throws MalformedURLException {


        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setApp("/Users/prathameshingale/Downloads/ApiDemos.apk");

        // Optional: suppress the visible keyboard throughout the session.
        // options.setCapability("appium:hideKeyboard", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("API Demos state: " + driver.queryAppState(API_DEMOS_PACKAGE));
    }

    @Test(priority = 1)
    public void testAndroidNavigation() throws InterruptedException {


        // API Demos is already launched by @BeforeMethod.
        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        System.out.println("HOME pressed - Android home screen displayed");
        Thread.sleep(3000);

        // Switch to Google Maps, which is already installed on the emulator.
        driver.activateApp(MAPS_PACKAGE);
        System.out.println("Google Maps brought to foreground");
        Thread.sleep(3000);

        driver.pressKey(new KeyEvent(AndroidKey.APP_SWITCH));
        System.out.println("Recent Apps opened");
        Thread.sleep(3000);

        // Swipe up to remove the Google Maps card from Recent Apps
        Dimension screenSize = driver.manage().window().getSize();
        driver.executeScript("mobile: swipeGesture", Map.of(
                "left", screenSize.getWidth() / 4,
                "top", screenSize.getHeight() / 5,
                "width", screenSize.getWidth()  * 2,
                "height", screenSize.getHeight() * 3 / 5,
                "direction", "up",
                "percent", 0.85
        ));
        System.out.println("Swipe up performed on Recent Apps");
        Thread.sleep(3000);

        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        System.out.println("BACK pressed");

        // Return to our test application.
        driver.activateApp(API_DEMOS_PACKAGE);
        System.out.println("API Demos brought to foreground");
        Thread.sleep(3000);

        // Terminate API Demos
        boolean terminated = driver.terminateApp(API_DEMOS_PACKAGE);
        System.out.println("API Demos terminated: " + terminated);
        System.out.println("App state after termination: " + driver.queryAppState(API_DEMOS_PACKAGE));
        Thread.sleep(3000);
    }

    @Test(priority = 2)
    public void testKeyboardVisibilityAndHide() throws InterruptedException {


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(AppiumBy.accessibilityId("App")).click();
        driver.findElement(AppiumBy.accessibilityId("Search")).click();
        driver.findElement(AppiumBy.accessibilityId("Invoke Search")).click();

        WebElement queryInput = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("io.appium.android.apis:id/txt_query_prefill")));
        queryInput.click();
        Thread.sleep(3000);

        queryInput.sendKeys("Appium Automation");
        Thread.sleep(3000);

        boolean keyboardVisible = driver.isKeyboardShown();
        System.out.println("Keyboard shown: " + keyboardVisible);
        Thread.sleep(3000);
        if (keyboardVisible) {
            driver.hideKeyboard();
            Thread.sleep(3000);
        }
        System.out.println("Keyboard shown after hideKeyboard(): " + driver.isKeyboardShown());
    }

    @Test(priority = 3)
    public void testAndroidKeyEventsAndEditorAction() {


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(AppiumBy.accessibilityId("App")).click();
        driver.findElement(AppiumBy.accessibilityId("Search")).click();
        driver.findElement(AppiumBy.accessibilityId("Invoke Search")).click();

        // Step 1 - Open Android Search
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("io.appium.android.apis:id/btn_start_search"))).click();
        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("android:id/search_src_text")));
        searchInput.click();

        // Step 2 - Type "appium" using Android key events
        driver.pressKey(new KeyEvent(AndroidKey.A));
        driver.pressKey(new KeyEvent(AndroidKey.P));
        driver.pressKey(new KeyEvent(AndroidKey.P));
        driver.pressKey(new KeyEvent(AndroidKey.I));
        driver.pressKey(new KeyEvent(AndroidKey.U));
        driver.pressKey(new KeyEvent(AndroidKey.M));
        System.out.println("Typed using Android key events: appium");

        // Step 3 - Submit search using ENTER
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
        System.out.println("ENTER key event sent");

        // Step 4 - Return from search results
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        System.out.println("BACK key event sent");

        // Step 5 - Open Search again
        if (driver.findElements(AppiumBy.id("io.appium.android.apis:id/btn_start_search")).isEmpty()) {
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
        }
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("io.appium.android.apis:id/btn_start_search"))).click();
        WebElement secondSearchInput = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("android:id/search_src_text")));
        secondSearchInput.click();
        driver.pressKey(new KeyEvent(AndroidKey.A));
        driver.pressKey(new KeyEvent(AndroidKey.P));
        driver.pressKey(new KeyEvent(AndroidKey.P));
        driver.pressKey(new KeyEvent(AndroidKey.I));
        driver.pressKey(new KeyEvent(AndroidKey.U));
        driver.pressKey(new KeyEvent(AndroidKey.M));

        // Perform the keyboard's Search editor action
        driver.executeScript("mobile: performEditorAction", Map.of("action", "search"));
        System.out.println("Keyboard IME Search action performed");
    }

    @Test(priority = 4)
    public void testApplicationBackgroundAndForeground() {

        System.out.println("Initial state: " + driver.queryAppState(API_DEMOS_PACKAGE));
        // Background the app briefly, then Appium restores it.
        driver.runAppInBackground(Duration.ofSeconds(3));
        System.out.println("State after background cycle: " + driver.queryAppState(API_DEMOS_PACKAGE));

        boolean terminated = driver.terminateApp(API_DEMOS_PACKAGE);
        System.out.println("Application terminated: " + terminated);
        System.out.println("State after termination: " + driver.queryAppState(API_DEMOS_PACKAGE));

        driver.activateApp(API_DEMOS_PACKAGE);
        System.out.println("State after activation: " + driver.queryAppState(API_DEMOS_PACKAGE));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Appium session closed");
        }
    }
}
