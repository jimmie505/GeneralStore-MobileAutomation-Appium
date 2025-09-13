package Pages;

import Utils.LogsUtils;
import Utils.Utility;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class P03_CartPage {
    AndroidDriver driver;
    private static final By cartPageTitle = By.id("com.androidsample.generalstore:id/toolbar_title");
    private static final By productPrices = By.id("com.androidsample.generalstore:id/productPrice");
    private static final By totalPrice = By.id("com.androidsample.generalstore:id/totalAmountLbl");
    private static final By purchasingButton = By.id("com.androidsample.generalstore:id/btnProceed");
    private static final By checkBox = By.xpath("//android.widget.CheckBox[@text=\"Send me e-mails on discounts related to selected products in future\"]");
    private static final By backButton = By.id("com.androidsample.generalstore:id/appbar_btn_back");


    public P03_CartPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public WebElement gettingCartPageTitle(){
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.presenceOfElementLocated(cartPageTitle));
        return driver.findElement(cartPageTitle);
    }


    public P03_CartPage scrollingPageDown(){
        Utility.scrollDown(driver);
        return this;
    }
    public String gettingAllProductPrices(){
        float totalPrice = 0;
        List<WebElement> prices = driver.findElements(productPrices);
        LogsUtils.info("the number of the products in the cart : " + prices.size());
        for (int i = 1 ; i <= prices.size() ; i++){
            By price = By.xpath("(//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productPrice\"])["+i+"]");
            String priceText = driver.findElement(price).getText();
            float priceFloat = Float.parseFloat(priceText.replace("$",""));
            LogsUtils.info("the price as a float number " + priceFloat);
            totalPrice += priceFloat;
        }
        LogsUtils.info("the calculated total price is : " + totalPrice);
        return String.valueOf(totalPrice);
    }

    public String gettingTotalPriceFromCart(){
        String cartTotal = Utility.getText(driver,totalPrice);
        float cartTotalF = Float.parseFloat(cartTotal.replace("$",""));
        LogsUtils.info("the total price from the cart page : " + cartTotal);
        return String.valueOf(cartTotalF);
    }

    public boolean comparingPrices(){
        return gettingAllProductPrices().equals(gettingTotalPriceFromCart());
    }

    public void clickingOnCheckoutButton(){
        Utility.clickElement(driver,purchasingButton);
    }

    public P03_CartPage checkTheCheckbox(){
        Utility.clickElement(driver,checkBox);
        return this;
    }
    public void clickingOnBackButton(){
        Utility.clickElement(driver,backButton);
    }

}
