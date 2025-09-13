package Pages;

import Utils.LogsUtils;
import Utils.Utility;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static DriverManager.DriverManager.*;

public class P01_UserInfoPage {
    AndroidDriver driver;

    private static final By countryButton = By.id("com.androidsample.generalstore:id/spinnerCountry");
    private static final By EgyptCountry = By.xpath("//*[@text='Egypt']");
    private static final By CostaRicaCountry = By.xpath("//*[@text='Costa Rica']");
    private static final By name = By.id("com.androidsample.generalstore:id/nameField");
    private static final By maleGender = By.xpath("//*[@text='Male']");
    private static final By femaleGender = By.xpath("//*[@text='Female']");
    private static final By letsShopButton = By.id("com.androidsample.generalstore:id/btnLetsShop");
    private static final By generalStoreTitle = By.id("com.androidsample.generalstore:id/toolbar_title");
    private static final By errorMsg = By.xpath("//android.widget.Toast[@text=\"Please enter your name\"]");
    private static final By loginPageTitle = By.xpath("//android.widget.TextView[@text='General Store']");


    public P01_UserInfoPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public P01_UserInfoPage clickToChooseCountry(){
        Utility.clickElement(driver,countryButton);
        return this;
    }

    public boolean gettingLoginPageTitle(){
        new WebDriverWait(driver,Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(loginPageTitle));
        return driver.findElement(loginPageTitle).isDisplayed();
    }

    public P01_UserInfoPage scrollToCountry(String attribute, String value){
        Utility.scrollToElement(driver,attribute,value);
        return this;
    }

    public P01_UserInfoPage clickOnTheCountryEgypt(){
        Utility.clickElement(driver, EgyptCountry);
        return this;
    }
    public P01_UserInfoPage clickOnTheCountryCostaRica(){
        Utility.clickElement(driver, CostaRicaCountry);
        return this;
    }
    public P01_UserInfoPage enterName(String yourName){
        Utility.sendData(driver,name,yourName);
        return this;
    }
    public P01_UserInfoPage selectingMaleGender(){
        Utility.clickElement(driver,maleGender);
        return this;
    }
    public P01_UserInfoPage selectingFemaleGender(){
        Utility.clickElement(driver,femaleGender);
        return this;
    }
    public P02_LandingPage clickOnLetsShopButton(){
        Utility.clickElement(driver,letsShopButton);
        return new P02_LandingPage(driver);
    }

    public WebElement findLoginPageTitle(){
        return   driver.findElement(generalStoreTitle);
    }

    public String gettingErrorMsg(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(errorMsg));
        String text = element.getText();
        LogsUtils.info("the error msg is : " + text );
        return text;

    }

}
