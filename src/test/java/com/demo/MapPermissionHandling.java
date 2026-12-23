package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;
import java.util.List;

public class MapPermissionHandling {

    @Test
    public void handleLocationPermissionPopup() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("17");
        options.setAppPackage("com.mmi.maps");
        options.setAppActivity("com.mmi.maps.ui.activities.HomeScreenActivity");

        // Active settings for manually handling permissions in this demonstration.
        options.setNoReset(false);             // Allow the normal app reset during session setup.
        options.setFullReset(false);           // Do not force uninstall/reinstall.
        options.setAutoGrantPermissions(false); // Leave eligible permission prompts for the tester.

        // Alternative settings to teach, but do not enable together with the ones above:
        // options.setNoReset(true);              // Preserve application data and permissions.
        // options.setFullReset(true);            // Full uninstall/reinstall requires an installable app source.
        // options.setAutoGrantPermissions(true); // Grant eligible runtime permissions automatically.

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Wait until Android displays its location-permission modal.
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.android.permissioncontroller:id/grant_dialog")));

        List<WebElement> permissionButtons = driver.findElements(AppiumBy.xpath("//android.widget.Button"));

        // Print available choices, then select "While using the app".
        for (WebElement button : permissionButtons) {

            String buttonText = button.getText();
            System.out.println("Permission option: " + buttonText);

            if ("While using the app".equals(buttonText)) {
                button.click();
                break;
            }
        }

        // This app showed a second permission prompt in the demonstrated flow.
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button"))).click();

        System.out.println("Both permission prompts handled");

        // Quit the session
        driver.quit();
        System.out.println("Appium session closed");

    }
}
