package Listeners;

import Utils.LogsUtils;
import Utils.Utility;
import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import static DriverManager.DriverManager.getDriver;

public class ITest implements ITestListener {
    public void onTestFailure(ITestResult result) {
        AndroidDriver driver = getDriver();
        try {
            if (driver!= null&& driver.getSessionId()!= null){
                LogsUtils.info("TC " + result.getTestName() + " failed");
                Utility.takingScreenshot(getDriver(),result.getMethod().getMethodName());
            }
            else
                LogsUtils.info("Cannot take screenshot, driver session is null/closed");
        } catch (Exception e) {
            e.getMessage();
        }



    }
}
