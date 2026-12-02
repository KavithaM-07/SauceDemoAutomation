package tests;

import base.BaseTest;
import listeners.TestListener;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.SauceDemoLoginPage;
import utils.TestDataProvider;

@Listeners(TestListener.class)
public class SauceDemoDataDrivenLoginTest extends BaseTest {
    @Test(
            dataProvider = "sauceDemoLoginData",
            dataProviderClass = TestDataProvider.class
    )
    public void loginWithExcelData(
            String testDataId,
            String website,
            String scenario,
            String username,
            String password,
            String expectedResult) {

        driver.get("https://www.saucedemo.com");

        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        if (scenario.equalsIgnoreCase("Valid login")) {

            wait.until(ExpectedConditions.urlContains("inventory"));

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory"),
                    "Login was not successful: " + testDataId
            );

        } else {

            String errorMessage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.className("error-message-container")
                    )
            ).getText();

            Assert.assertFalse(
                    errorMessage.isEmpty(),
                    "Expected error message was not displayed: " + testDataId
            );
        }
    }
}
