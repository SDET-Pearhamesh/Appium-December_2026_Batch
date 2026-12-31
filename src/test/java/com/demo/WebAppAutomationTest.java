package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class WebAppAutomationTest {

    private AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {

        // Configure the Android emulator to launch Google Chrome.
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setCapability("browserName", "Chrome");

        // Connect to the Appium server and start a browser session.
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

        // Implicit wait: allow up to 10 seconds to locate an element.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void verifyWebFormAndBrowserNavigation() throws InterruptedException {

        // STEP 1: Open the practice webpage.
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // STEP 2: Print the current URL and page title.
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        String pageTitle = driver.getTitle();
        System.out.println("Page title: " + pageTitle);

        // STEP 3: Hard assertions stop this test immediately if they fail.
        Assert.assertEquals(pageTitle, "Web form", "Unexpected page title");

        int expectedCount = 100;
        Assert.assertEquals(expectedCount, 100, "Count did not match");

        // STEP 4: Locate the text field, verify visibility, and enter text.
        WebElement textField = driver.findElement(By.id("my-text-id"));
        boolean isTextFieldVisible = textField.isDisplayed();
        Assert.assertTrue(isTextFieldVisible, "Text field is not visible");
        textField.sendKeys("Appium");

        // STEP 5: Locate Submit using its visible text (XPath).
        By submitButtonLocator = By.xpath("//button[text()='Submit']");
        WebElement submitButton = driver.findElement(submitButtonLocator);

        // Bring the Submit button into view before clicking.
        driver.executeScript("arguments[0].scrollIntoView(true);", submitButton);

        // STEP 6: Explicit wait (WebDriverWait): default polling is 500 ms.
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        explicitWait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));

        // STEP 7: Fluent wait: custom timeout, polling, and ignored exception.
        Wait<AndroidDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofMillis(200))
                .ignoring(ElementClickInterceptedException.class);

        fluentWait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));

        // STEP 8: Submit the form.
        submitButton.click();
        Thread.sleep(3000); // Pause to observe the result during the demo.

        // STEP 9: Demonstrate browser navigation.
        driver.navigate().back();
        Thread.sleep(3000);

        driver.navigate().forward();
        Thread.sleep(3000);

        // Android hardware/system Back key (different from browser history API).
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        Thread.sleep(3000);

        driver.navigate().refresh();
        Thread.sleep(3000);

    }

    @Test
    public void uploadFile() {

        // Open the upload page.
        driver.get("https://the-internet.herokuapp.com/upload");
        // Select the file downloaded on the Android device.
        WebElement chooseFile = driver.findElement(By.id("file-upload"));

        chooseFile.sendKeys("/sdcard/Download/upload-file.txt");

        // Upload the selected file.
        driver.findElement(By.id("file-submit")).click();

        // Verify successful upload.
        String uploadedFile = driver.findElement(By.id("uploaded-files")).getText();

        Assert.assertEquals(uploadedFile, "upload-file.txt");
    }

    @Test(priority = 1)
    public void downloadFile() {

        // Open the download page.
        driver.get("https://the-internet.herokuapp.com/download");

        // Download the selected file.
        WebElement file = driver.findElement(By.linkText("upload-file.txt"));
        file.click();

        System.out.println("Download requested: upload-file.txt");
    }

    @Test(priority = 4)
    public void hardAndSoftAssertions() {

        String courseName = "Appium";
        int version = 4;
        boolean isSuccessful = false;

        // Hard assert: execution stops at the first failure.
        Assert.assertTrue(isSuccessful); // Intentionally fails.
        Assert.assertEquals(version, 5);
        Assert.assertEquals(version, 5, "Version did not match");
        Assert.assertEquals(courseName, "Appium", "Course name did not match");

        // To demonstrate soft assertions, comment out failing hard asserts above.
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(isSuccessful);
        softAssert.assertEquals(version, 5, "Version did not match");
        softAssert.assertAll(); // Required to report collected failures.

    }

    @Test(priority = 3)
    public void openAndroidNotifications() throws InterruptedException {

        driver.get("https://the-internet.herokuapp.com/download");

        // Open the notification panel and print visible text.
        driver.openNotifications();
        Thread.sleep(2000);

        List<WebElement> texts = driver.findElements(By.className("android.widget.TextView"));

        for (WebElement element : texts) {

            String value = element.getText();

            if (!value.isEmpty()) {
                System.out.println("Notification: " + value);
            }
        }

        // To close notification - press back (easy) or do swipe gesture
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

    @Test(priority = 2)
    public void readAndWriteClipboard() {

        // Copy text into clipboard, then read it back.
        String expectedText = "Appium Day 16 - Clipboard";
        driver.setClipboardText(expectedText);
        String clipboardText = driver.getClipboardText();

        // Enter the copied text into API Demos' Search field.
        driver.findElement(AppiumBy.accessibilityId("App")).click();
        driver.findElement(AppiumBy.accessibilityId("Search")).click();
        driver.findElement(AppiumBy.accessibilityId("Invoke Search")).click();

        WebElement searchField = driver.findElement(AppiumBy.id("io.appium.android.apis:id/txt_query_prefill"));
        searchField.sendKeys(clipboardText);
        Assert.assertEquals(searchField.getText(), expectedText);
    }

}
