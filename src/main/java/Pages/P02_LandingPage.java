package Pages;

import Utils.LogsUtils;
import Utils.Utility;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.*;

public class P02_LandingPage {
    private AndroidDriver driver;
    static int counter = 0;
    private static final By productTitle = By.id("com.androidsample.generalstore:id/toolbar_title");
    private static final By numberOnCartIcon = By.id("com.androidsample.generalstore:id/counterText");
    private static final By addedProductsToCart3 = By.id("com.androidsample.generalstore:id/productAddCart");
    private static final By cartIcon = By.id("com.androidsample.generalstore:id/appbar_btn_cart");
    private static final By allProductsInLandingPage = By.xpath("//android.widget.ImageView[@resource-id=\"com.androidsample.generalstore:id/productImage\"]");
    private static final By backButton = By.id("com.androidsample.generalstore:id/appbar_btn_back");
    private static final By emptyCartMessage = By.xpath("//android.widget.Toast[@text=\"Please add some product at first\"]");
    private static final By productPageTitle = By.xpath("//android.widget.TextView[@text='Products']");



    public P02_LandingPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public By gettingCartIcon(){
        return cartIcon;
    }

    public WebElement gettingProductPageTitle(){
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.presenceOfElementLocated(productPageTitle));
        return driver.findElement(productPageTitle);
    }

    public boolean assertingLogin(){
        new WebDriverWait(driver, Duration.ofSeconds(7)).until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        return driver.findElement(productTitle).isDisplayed();
    }

    public P02_LandingPage setAddedProductsToCart(int noOfProd){
        for (int i = 1 ; i <= noOfProd ; i ++){
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.presenceOfElementLocated(addedProductsToCart3));

            List <WebElement> products = driver.findElements(addedProductsToCart3);
            LogsUtils.info("number of product in list : "+ products.size());
            Set<WebElement> setProducts = new HashSet<>(products);
            List<WebElement> listProducts = new ArrayList<>(setProducts);
            if (setProducts.isEmpty()) {
                throw new RuntimeException("No products found on screen!");
            }

           int randomProd = Utility.generateRandomNumber(setProducts.size());
            LogsUtils.info("Random product index on screen: " + randomProd);

            WebElement product = listProducts.get(randomProd);
            new WebDriverWait(driver,Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(product));
            product.click();
            counter++;
            Utility.scrollDown(driver);
        }
        LogsUtils.info("counter value : " + counter);
        return new P02_LandingPage(driver);
    }


    public String gettingNumberFromCartIcon(){
        LogsUtils.info("number on cart icon is : " + driver.findElement(numberOnCartIcon).getText());
        return driver.findElement(numberOnCartIcon).getText();
    }

    public boolean comparingNumberOfAddedProductsToTheCartIconNumber(){
        return gettingNumberFromCartIcon().equals(String.valueOf(counter));
    }

    public P03_CartPage clickingOnCartIcon(){
        Utility.clickElement(driver,cartIcon);
        return new P03_CartPage(driver);
    }

    public int gettingAllProductInLandingPage(){
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(addedProductsToCart3));
        int counter = 0;
        //By locator = null;
        while (counter<10) {
            List<WebElement>products = driver.findElements(addedProductsToCart3);

                for (WebElement product : products) {
                   // locator = By.xpath("(//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productAddCart\"])["+i+"]");
                    new WebDriverWait(driver, Duration.ofSeconds(10))
                            .until(ExpectedConditions.presenceOfElementLocated(addedProductsToCart3));
                    //String text = Utility.getText(driver, addedProductsToCart3);
                    String text = product.getText();
                    if (text.equals("ADD TO CART")) {
                        product.click();
                        //Utility.clickElement(driver, addedProductsToCart3);
                        counter++;
                    }
                    Utility.scrollDown(driver);
                }
        }
        return counter;
        }
        public void clickingOnBackButton(){
        Utility.clickElement(driver,backButton);
        }

        public String gettingEmptyCartMessage(){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(emptyCartMessage));
        String msg = element.getText();
        LogsUtils.info("the error msg is : " + msg );
        return msg;
        }

    }

