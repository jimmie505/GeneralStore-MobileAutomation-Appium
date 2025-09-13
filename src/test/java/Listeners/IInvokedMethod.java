package Listeners;

import Pages.P02_LandingPage;
import Utils.LogsUtils;
import Utils.Utility;
import io.appium.java_client.android.AndroidDriver;
import org.testng.IInvokedMethodListener;
import org.testng.ITestContext;
import org.testng.ITestResult;

import static DriverManager.DriverManager.getDriver;

public class IInvokedMethod implements IInvokedMethodListener {
    public void beforeInvocation(org.testng.IInvokedMethod method, ITestResult testResult, ITestContext context) {
    }

    public void afterInvocation(org.testng.IInvokedMethod method, ITestResult testResult, ITestContext context) {
//        if (testResult.getStatus()==ITestResult.FAILURE) {
//            LogsUtils.info("TC " + testResult.getTestName() + " failed");
//            Utility.takingScreenshot(getDriver());
//        }
    }
}
