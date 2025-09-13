package Pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P04_WebsitePage {
    AndroidDriver driver;
    private static final By googleTitle = By.xpath("//android.widget.Image[@text=\"Google\"]");

    public P04_WebsitePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public boolean gettingTitleOfWebsitePage(){
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.visibilityOfElementLocated(googleTitle));
        return driver.findElement(googleTitle).isDisplayed();
    }

}
