package listeners;

import base.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentReportManager;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestListener implements ITestListener {

    private static final ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = ExtentReportManager
                .getReportInstance()
                .createTest(result.getName());

        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        BaseTest testClass = (BaseTest) result.getInstance();
        WebDriver driver = testClass.getDriver();

        if (driver != null) {
            try {
                File source = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

                Path destination = Paths.get(
                        "screenshots",
                        result.getName() + "_" +
                                System.currentTimeMillis() + ".png"
                );

                Files.createDirectories(destination.getParent());
                Files.copy(source.toPath(), destination);

                System.out.println(
                        "Screenshot saved: " +
                                destination.toAbsolutePath()
                );

                extentTest.get().fail(
                        result.getThrowable(),
                        MediaEntityBuilder.createScreenCaptureFromPath(
                                destination.toAbsolutePath().toString()
                        ).build()
                );

            } catch (Exception e) {
                e.printStackTrace();
                extentTest.get().fail(result.getThrowable());
            }
        } else {
            extentTest.get().fail(result.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        extentTest.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.getReportInstance().flush();
    }
}
