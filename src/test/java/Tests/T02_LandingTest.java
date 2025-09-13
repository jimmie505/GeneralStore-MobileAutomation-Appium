package Tests;

import Pages.P01_UserInfoPage;
import Pages.P02_LandingPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import Listeners.*;

import java.net.MalformedURLException;

import static DriverManager.DriverManager.getDriver;
import static DriverManager.DriverManager.setDriver;

@Listeners({IInvokedMethod.class, ITest.class})
public class T02_LandingTest {
    @BeforeMethod
    public void setup () throws MalformedURLException {
        setDriver();
    }

    @Test
    public void addingProductsToCart(){
        new P01_UserInfoPage(getDriver())
                .enterName("jimmie")
                .selectingMaleGender()
                .clickOnLetsShopButton()
                .setAddedProductsToCart(3);
        Assert.assertTrue(new P02_LandingPage(getDriver()).comparingNumberOfAddedProductsToTheCartIconNumber());
    }

    @Test
    public void addingAllProductsToCart(){
        new P01_UserInfoPage(getDriver())
                .enterName("jimmie")
                .selectingMaleGender()
                .clickOnLetsShopButton()
                .gettingAllProductInLandingPage();
        Assert.assertEquals(new P02_LandingPage(getDriver()).gettingNumberFromCartIcon(),String.valueOf(10));
    }

 @Test
    public void checkTheFunctionalityOfBackButton(){
        new P01_UserInfoPage(getDriver())
                .enterName("jimmie")
                .selectingMaleGender()
                .clickOnLetsShopButton()
                .clickingOnBackButton();
        Assert.assertTrue(new P01_UserInfoPage(getDriver()).gettingLoginPageTitle());
    }
    @Test
    public void clickingOnCartIconWhenCartIsEmpty(){
        new P01_UserInfoPage(getDriver())
                .enterName("jimmie")
                .selectingMaleGender()
               .clickOnLetsShopButton();
        P02_LandingPage p02 = new P02_LandingPage(getDriver());
                p02.clickingOnCartIcon();
                Assert.assertEquals(p02.gettingEmptyCartMessage(),"Please add some product at first");
    }



}
