package Tests;

import Pages.P01_UserInfoPage;
import Pages.P02_LandingPage;
import Pages.P03_CartPage;
import Pages.P04_WebsitePage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

import static DriverManager.DriverManager.getDriver;
import static DriverManager.DriverManager.setDriver;
import Listeners.*;

@Listeners({IInvokedMethod.class, ITest.class})
public class T03_CartTest {
    @BeforeMethod
    public void setup () throws MalformedURLException {
       setDriver();
    }
    @Test
    public void navigateToCartPage(){
        new P01_UserInfoPage(getDriver())
                .enterName("jimmie")
                .selectingMaleGender()
                .clickOnLetsShopButton()
                .setAddedProductsToCart(3)
                .clickingOnCartIcon();

        Assert.assertTrue(new P03_CartPage(getDriver()).gettingCartPageTitle().isDisplayed(),
                "the navigation to cart page isn't done successfully !!");
    }

    @Test
    public void confirmCartTotalPrice(){
        new P01_UserInfoPage(getDriver())
                .enterName("jimmie")
                .selectingMaleGender()
                .clickOnLetsShopButton()
                .setAddedProductsToCart(3)
                .clickingOnCartIcon()
                .scrollingPageDown()
                .gettingAllProductPrices();

        Assert.assertTrue(new P03_CartPage(getDriver()).comparingPrices(),"the total price is wrong!!");
    }

    @Test
    public void redirectingToTheWebsite(){
        new P01_UserInfoPage(getDriver())
                .enterName("jimmie")
                .selectingMaleGender()
                .clickOnLetsShopButton()
                .setAddedProductsToCart(3)
                .clickingOnCartIcon()
                .clickingOnCheckoutButton();

        Assert.assertTrue(new P04_WebsitePage(getDriver()).gettingTitleOfWebsitePage(),"the redirection is wrong !!");


    }
    @Test
    public void checkingTheMailCheckBoxAndNavigateToWebsite(){
        new P01_UserInfoPage(getDriver())
                .enterName("jimmie")
                .selectingMaleGender()
                .clickOnLetsShopButton()
                .setAddedProductsToCart(3)
                .clickingOnCartIcon()
                .checkTheCheckbox()
                .clickingOnCheckoutButton();

        Assert.assertTrue(new P04_WebsitePage(getDriver()).gettingTitleOfWebsitePage(),"the redirection is wrong !!");
    }

    @Test
    public void checkTheFunctionalityOfBackButton(){
        new P01_UserInfoPage(getDriver())
                .enterName("jimmie")
                .selectingMaleGender()
                .clickOnLetsShopButton()
                .setAddedProductsToCart(3)
                .clickingOnCartIcon()
                .clickingOnBackButton();
        Assert.assertTrue(new P02_LandingPage(getDriver()).gettingProductPageTitle().isDisplayed());
    }

}
