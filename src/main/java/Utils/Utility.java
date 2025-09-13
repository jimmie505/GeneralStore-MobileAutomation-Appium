package Utils;


import com.assertthat.selenium_shutterbug.core.Capture;
import com.assertthat.selenium_shutterbug.core.Shutterbug;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.*;

public class Utility {

    public static void clickElement(AndroidDriver driver, By locator){
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.elementToBeClickable(locator));
        driver.findElement(locator).click();
    }

    public static void sendData(AndroidDriver driver, By locator, String key){
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).sendKeys(key);
    }

    public static String getText (AndroidDriver driver, By locator){
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfElementLocated(locator));
     return    driver.findElement(locator).getText();
    }

    public static void scrollToElement(AndroidDriver driver,String attribute,String value){
        driver.findElement(AppiumBy.androidUIAutomator
                ("new UiScrollable(new UiSelector()).scrollIntoView("+attribute+"(\""+value+"\"))"));
    }

    public static int generateRandomNumber(int upperBound){
       return   new Random().nextInt(upperBound);
    }

    public static Set<Integer> generatingUniqueNumber(int numberOfProductsNeeded, int upperBound){
        Set<Integer> generateUniqueNumbers = new HashSet<>();
        while (generateUniqueNumbers.size() < numberOfProductsNeeded){
            int random = generateRandomNumber(upperBound);
            generateUniqueNumbers.add(random);
        }
        return generateUniqueNumbers;
    }

    //TODO : scroll to a certain element function
    public static void scrollToCertainElement(AndroidDriver driver, By locator){
        boolean found = false;
        int maxScrolls = 15;
        int counter = 0 ;
        while (!found && counter < maxScrolls ){
            try {
                if (driver.findElement(locator).isDisplayed()){
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                    wait.until(ExpectedConditions.elementToBeClickable(locator));
                    found = true;
                    break;
                }
            } catch (Exception e) {

            }

            Map<String, Object> params = new HashMap<>();
            params.put("left", 100);
            params.put("top", 200);
            params.put("width", 500);
            params.put("height", 1000);
            params.put("direction", "down");
            params.put("percent", 0.8);
            ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", params);

            counter++;
        }


    }

    //TODO : simple scroll down function
    public static void scrollDown(AndroidDriver driver) {
        Map<String, Object> params = new HashMap<>();
        params.put("left", 100);
        params.put("top", 200);
        params.put("width", 500);
        params.put("height", 900);
        params.put("direction", "down");
        params.put("percent", 1);

        driver.executeScript("mobile: scrollGesture", params);
    }

    public static WebElement byToWeb(AndroidDriver driver, By locator){
        return driver.findElement(locator);
    }

//TODO : taking full screenshot function
    public static void takingFullScreenshot(AndroidDriver driver){
        try {
            Shutterbug.shootPage(driver, Capture.FULL_SCROLL)
                    .save("D:\\Automation_Projects\\Appium\\GeneralStoreMobileAutomation\\test-outputs\\Screenshots");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static String screenshotPath = "test-outputs/Screenshots/";
    //TODO : taking screenshot function
    public static void takingScreenshot(AndroidDriver driver,String fileName)  {
        try {
            File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//             fileName = "screenshot_"+System.currentTimeMillis()+".png";
            File target = new File( screenshotPath + fileName + ".png");
            FileUtils.copyFile(src,target);
            Allure.addAttachment(fileName, Files.newInputStream(Path.of(target.getPath())));
        } catch (Exception e) {
            e.printStackTrace();
        }


    }


}
