package com.demo;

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

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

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
}
