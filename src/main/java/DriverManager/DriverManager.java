package DriverManager;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverManager {
    private static ThreadLocal<AndroidDriver> driverThreadLocal = new ThreadLocal<>();

    public static void setDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("jimmie");
        options.setPlatformName("Android");
        options.setApp("D:\\Automation_Projects\\Appium\\GeneralStoreMobileAutomation\\Apps\\General-Store.apk");
        options.setCapability("newCommandTimeout", 300);
        options.setCapability("uiautomator2ServerLaunchTimeout", 60000);
        options.setCapability("uiautomator2ServerInstallTimeout", 60000);
        driverThreadLocal.set(new AndroidDriver(new URL("http://127.0.0.1:4723"),options));
    }




    public static AndroidDriver getDriver (){
       return driverThreadLocal.get();
    }
}
