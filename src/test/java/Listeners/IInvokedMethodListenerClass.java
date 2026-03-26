package Listeners;

import Utilities.LogUtils;
import Utilities.Utility;
import io.qameta.allure.Allure;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestContext;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static DriverFactory.DriverFactory.getDriver;

public class IInvokedMethodListenerClass implements IInvokedMethodListener {

    public void beforeInvocation(IInvokedMethod method, ITestResult testResult, ITestContext context) {
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult, ITestContext context) {
        //   Utility.takeFullScreenshot(getDriver(), new P02_LandingPage(getDriver()).getNumberOfProductsOnCartICON());
        if (testResult.getStatus() == ITestResult.FAILURE) {
            LogUtils.info("Test Case " + testResult.getName() + " failed");
            try {
                Utility.takeScreenShot(getDriver(), testResult.getName());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        File logFile = Utility.getLatestFile(LogUtils.LOGS_PATH);
        try {
            Allure.addAttachment("logs.log", Files.readString(Path.of(logFile.getPath())));//تحول محتوى ملف ال Log إلى نص (String)
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}