package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.Point;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Map;



public class MobileActionsAndControl {

    private static final String APP_PACKAGE = "io.appium.android.apis";
    private static final String APP_PATH = "/Users/prathameshingale/Downloads/ApiDemos.apk";

    // Keep false to preserve today's behavior. Change to true to demonstrate uninstalling.
    private static final boolean UNINSTALL_AFTER_EACH_TEST = false;

    AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {

        // Tell Appium which device and application to use.
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setApp(APP_PATH);

        // Start in landscape; an individual test can rotate the screen later.
        options.setCapability("appium:orientation", "LANDSCAPE");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("Appium session started: " + driver.getSessionId());

        // Check installation and launch the application if needed.
        boolean installed = driver.isAppInstalled(APP_PACKAGE);
        System.out.println("API Demos installed: " + installed);

        if (!installed) {
            driver.installApp(APP_PATH);
            System.out.println("API Demos installed using installApp().");
        }

        driver.activateApp(APP_PACKAGE);
        System.out.println("API Demos activated. State: " + driver.queryAppState(APP_PACKAGE));
    }

    @Test
    public void testScreenOrientation() throws InterruptedException {

        System.out.println("Initial orientation: " + driver.getOrientation());

        // Rotate to portrait mode.
        driver.rotate(ScreenOrientation.PORTRAIT);
        System.out.println("After rotating to portrait: " + driver.getOrientation());
        Thread.sleep(2000);

        // Rotate back to landscape mode.
        driver.rotate(ScreenOrientation.LANDSCAPE);
        System.out.println("After rotating to landscape: " + driver.getOrientation());
    }

    @Test
    public void testAlertDialog() {

        // Keep the API Demos menu easy to navigate for the demonstration.
        driver.rotate(ScreenOrientation.PORTRAIT);

        driver.findElement(AppiumBy.accessibilityId("App")).click();
        driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
        driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with a message")).click();

        String alertTitle = driver.findElement(AppiumBy.id("android:id/alertTitle")).getText();
        System.out.println("Alert title: " + alertTitle);

        // button1 is OK (positive); button2 is Cancel (negative).
        driver.findElement(AppiumBy.id("android:id/button1")).click();
        System.out.println("Alert closed by clicking OK.");

        // To demonstrate Cancel instead, use button2 while the dialog is open.
        // driver.findElement(AppiumBy.id("android:id/button2")).click();
    }

    @Test
    public void testDragAndDrop() throws InterruptedException {

        driver.rotate(ScreenOrientation.PORTRAIT);
        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();

        WebElement sourceDot = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_1"));
        WebElement targetDot = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_2"));
        String sourceElementId = ((RemoteWebElement) sourceDot).getId();

        // getPoint() gives the target's TOP-LEFT corner, not its center.
        Point targetTopLeft = targetDot.getRect().getPoint();
        int endX = targetTopLeft.getX() + (targetDot.getSize().getWidth() / 2);
        int endY = targetTopLeft.getY() + (targetDot.getSize().getHeight() / 2);
        System.out.println("Drop target center: X=" + endX + ", Y=" + endY);

        // Move the source dot to the calculated center of the target dot.
        driver.executeScript("mobile: dragGesture", Map.of(
                "elementId", sourceElementId,
                "endX", endX,
                "endY", endY,
                "speed", 1000
        ));

        Thread.sleep(2000);
        String resultText = driver.findElement(
                AppiumBy.id("io.appium.android.apis:id/drag_result_text")
        ).getText();
        System.out.println("Drag and drop result: " + resultText);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver == null) {
            return;
        }
        try {

            // To terminate app
            driver.terminateApp(APP_PACKAGE);

            if (UNINSTALL_AFTER_EACH_TEST && driver.isAppInstalled(APP_PACKAGE)) {
                boolean removed = driver.removeApp(APP_PACKAGE);
                System.out.println("API Demos uninstalled: " + removed);
            } else {
                System.out.println("API Demos kept installed after this test.");
            }
        } finally {
            driver.quit();
            System.out.println("Appium session closed.");
        }
    }
}
