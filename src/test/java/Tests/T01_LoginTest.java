package Tests;

import DriverManager.DriverManager;
import Pages.P01_UserInfoPage;
import Pages.P02_LandingPage;
import Utils.DataUtils;
import Utils.Utility;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import Listeners.*;

import java.net.MalformedURLException;

import static DriverManager.DriverManager.*;
@Listeners({IInvokedMethod.class, ITest.class})
public class T01_LoginTest {
    String NUMBER = DataUtils.gettingJsonData("number");
    String NAME = DataUtils.gettingJsonData("name");
    String SPECIAL_CHARACTERS = DataUtils.gettingJsonData("specialCharacters");
    String LONG_INPUT = DataUtils.gettingJsonData("long");
    String ONE_CHARACTER = DataUtils.gettingJsonData("oneCharacter");
    String UPPERCASE = DataUtils.gettingJsonData("uppercase");
    String SPACES = DataUtils.gettingJsonData("spaces");

    @BeforeMethod
    public void setup () throws MalformedURLException {
        setDriver();
    }
    @Description("valid login with valid data")
    @Severity(SeverityLevel.NORMAL)
    @Owner("tester1")
    @Epic("Authentication")
    @Feature("Login")
    @Story("-")
    @Test
    public void validLogin(){
        new P01_UserInfoPage(getDriver())
                .clickToChooseCountry()
                .scrollToCountry("text","Egypt")
                .clickOnTheCountryEgypt()
                .enterName(NAME)
                .selectingMaleGender()
                .clickOnLetsShopButton();
        Assert.assertTrue(new P02_LandingPage(getDriver()).assertingLogin());
    }

    @Test
    public void emptyNameLogin(){
        new P01_UserInfoPage(getDriver())
                .selectingMaleGender()
                .clickOnLetsShopButton();
        Assert.assertTrue(new P01_UserInfoPage(getDriver()).findLoginPageTitle().isDisplayed());
        Assert.assertEquals(new P01_UserInfoPage(getDriver()).gettingErrorMsg(),"Please enter your name");
    }

    @Description(" login with numbers in name field")
    @Severity(SeverityLevel.NORMAL)
    @Owner("tester1")
    @Epic("Authentication")
    @Feature("Login")
    @Story("-")
    @Test
    public void provideNumbersInName(){
        new P01_UserInfoPage(getDriver())
                .enterName(NUMBER)
                .selectingMaleGender()
                .clickOnLetsShopButton();
        Utility.takingScreenshot(getDriver(),"jimmie");
        Assert.assertTrue(new P02_LandingPage(getDriver()).assertingLogin());
    }

    @Test
    public void provideSpecialCharactersInName(){
        new P01_UserInfoPage(getDriver())
                .enterName(SPECIAL_CHARACTERS)
                .selectingMaleGender()
                .clickOnLetsShopButton();
        Assert.assertTrue(new P02_LandingPage(getDriver()).assertingLogin());
    }
    @Test
    public void tooLongInput(){
        new P01_UserInfoPage(getDriver())
                .enterName(LONG_INPUT)
                .selectingMaleGender()
                .clickOnLetsShopButton();
        Assert.assertTrue(new P02_LandingPage(getDriver()).assertingLogin());
    }
    @Test
    public void oneCharacterInput(){
        new P01_UserInfoPage(getDriver())
                .enterName(ONE_CHARACTER)
                .selectingMaleGender()
                .clickOnLetsShopButton();
        Assert.assertTrue(new P02_LandingPage(getDriver()).assertingLogin());
    }
    @Test
    public void spacesInInput(){
        new P01_UserInfoPage(getDriver())
                .enterName(SPACES)
                .selectingMaleGender()
                .clickOnLetsShopButton();
        Assert.assertTrue(new P02_LandingPage(getDriver()).assertingLogin());
    }
    @Test
    public void UpperCaseInput(){
        new P01_UserInfoPage(getDriver())
                .enterName(UPPERCASE)
                .selectingMaleGender()
                .clickOnLetsShopButton();
        Assert.assertTrue(new P02_LandingPage(getDriver()).assertingLogin());
    }

    @Test
    public void LoginAsFemale(){
        new P01_UserInfoPage(getDriver())
                .enterName("tester")
                .selectingFemaleGender()
                .clickOnLetsShopButton();
        Assert.assertTrue(new P02_LandingPage(getDriver()).assertingLogin());
    }

    @Test
    public void changingCountry(){
        new P01_UserInfoPage(getDriver())
                .clickToChooseCountry()
                .scrollToCountry("text","Egypt")
                .clickOnTheCountryEgypt()
                .clickToChooseCountry()
                .scrollToCountry("text","Costa Rica")
                .clickOnTheCountryCostaRica()
                .enterName("jimmie")
                .selectingMaleGender()
                .clickOnLetsShopButton();
        Assert.assertTrue(new P02_LandingPage(getDriver()).assertingLogin());
    }

//@AfterMethod
//    public void quit(){
//        getDriver().quit();
//}

}
