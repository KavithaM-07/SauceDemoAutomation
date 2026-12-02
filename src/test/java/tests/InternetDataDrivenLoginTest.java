package tests;

import base.BaseTest;
import listeners.TestListener;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.InternetLoginPage;
import utils.TestDataProvider;

@Listeners(TestListener.class)
public class InternetDataDrivenLoginTest extends BaseTest {
    @Test(
            dataProvider = "internetLoginData",
            dataProviderClass = TestDataProvider.class
    )
    public void loginWithExcelData(
            String testDataId,
            String website,
            String scenario,
            String username,
            String password,
            String expectedResult) {

        driver.get("https://the-internet.herokuapp.com/login");

        InternetLoginPage loginPage = new InternetLoginPage(driver);

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        if (scenario.equalsIgnoreCase("Valid login")) {

            wait.until(ExpectedConditions.urlContains("secure"));

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("secure"),
                    "Login was not successful: " + testDataId
            );

        } else {

            String errorMessage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("flash")
                    )
            ).getText();

            Assert.assertFalse(
                    errorMessage.isEmpty(),
                    "Expected error message was not displayed: " + testDataId
            );
        }
    }
}
