package com.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

public class AdvancedGestures {


    AndroidDriver driver;

    @BeforeMethod
    public void setup() throws MalformedURLException {

        // Step 1 - Tell Appium which phone and which app to use
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("ZA223Q29RM");
        options.setPlatformVersion("17");
        options.setApp("/Users/prathameshingale/Downloads/ApiDemos.apk");

        // Step 2 - Connect the client to the Appium Server
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @Test(priority = -1)
    public void longPressGesture(){

        // Navigate
        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
        driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();

        WebElement peopleNamesOption = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"People Names\"]"));

        String peopleNamesElementId = ((RemoteWebElement) peopleNamesOption).getId();

        driver.executeScript("mobile:longClickGesture" , Map.of("elementId" , peopleNamesElementId ,
                                                                       "duration" , 2000));


    }


    @Test(priority = 0)
    public void pinchGesture() throws InterruptedException {


        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        // UiScrollable searches within a scrollable list until WebView appears.
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"WebView\"));";
        WebElement webViewOption = driver.findElement(AppiumBy.androidUIAutomator(scrollCommand));
        webViewOption.click();

        WebElement webviewScreen = driver.findElement(AppiumBy.className("android.webkit.WebView"));

        String webviewElementId = ((RemoteWebElement) webviewScreen).getId();

        //Pinch open = zoom in
        driver.executeScript("mobile:pinchOpenGesture" , Map.of("elementId" , webviewElementId ,
                                                                       "percent" , 0.50 ,
                                                                       "speed" , 500));

        Thread.sleep(2000);

        //Pinch close = zoom out
        driver.executeScript("mobile:pinchCloseGesture" , Map.of("elementId" , webviewElementId ,
                                                                        "percent" , 0.50 , // 50 percent zoom
                                                                            "speed" , 500)); // 500 pixels per second

        Thread.sleep(2000);
    }


    @Test
    public void scrollGesture() throws InterruptedException {

        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        WebElement viewList = driver.findElement(AppiumBy.className("android.widget.ListView"));
        String listViewElementId = ((RemoteWebElement) viewList).getId();

        // Scroll gesture - to scroll down
        driver.executeScript("mobile:scrollGesture" , Map.of("elementId" , listViewElementId ,
                                                                    "direction" , "down" ,
                                                                    "percent" , 0.75
        ));

        Thread.sleep(2000);

        // Scroll gesture - to scroll down
        driver.executeScript("mobile:scrollGesture" , Map.of("elementId" , listViewElementId ,
                                                                    "direction" , "up" ,
                                                                    "percent" , 0.75
        ));

        Thread.sleep(2000);
    }


    @Test(priority = 4)
    public void swipeGesture() throws InterruptedException {

        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        driver.findElement(AppiumBy.accessibilityId("Gallery")).click();
        driver.findElement(AppiumBy.accessibilityId("1. Photos")).click();

        WebElement firstImage = driver.findElement(AppiumBy.xpath("(//android.widget.ImageView)[1]"));
        String firstImageElementId = ((RemoteWebElement) firstImage).getId();

        // Swipe to left
        driver.executeScript("mobile:swipeGesture" , Map.of( "elementId" , firstImageElementId ,
                                                                    "direction" , "left" ,
                                                                    "percent" , 0.75));

        Thread.sleep(2000);

        WebElement lastImage = driver.findElement(AppiumBy.xpath("(//android.widget.ImageView)[2]"));
        String lastImageElementId = ((RemoteWebElement)lastImage).getId();

        // Swipe to right
        driver.executeScript("mobile:swipeGesture" , Map.of( "elementId" , lastImageElementId ,
                                                                    "direction" , "right" ,
                                                                    "percent" , 0.75));

        Thread.sleep(2000); // up and Down

    }


    @Test(priority = 5)
    public void flingGesture() throws InterruptedException {

        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        WebElement viewList = driver.findElement(AppiumBy.className("android.widget.ListView"));
        String viewListElementId = ((RemoteWebElement) viewList).getId();

        // Fling gesture - to move down
        driver.executeScript("mobile:flingGesture" , Map.of("elementId" , viewListElementId ,
                                                                   "direction" , "down" ,
                                                                   "speed" , 5000));

        Thread.sleep(2000);

        // Fling gesture - to move up
        driver.executeScript("mobile:flingGesture" , Map.of("elementId" , viewListElementId ,
                                                                   "direction" , "up" ,
                                                                   "speed" , 5000));

        Thread.sleep(2000);

    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        // End the session only if the driver reference was initialized.
        if (driver != null) {
            driver.quit();
        }
    }
    }

