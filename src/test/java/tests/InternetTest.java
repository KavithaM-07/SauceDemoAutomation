package tests;

import base.BaseTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class InternetTest extends BaseTest {
    String baseUrl = "https://the-internet.herokuapp.com/";

    @Test
    public void validLoginTest() {
        driver.get(baseUrl + "login");
        InternetLoginPage loginPage = new InternetLoginPage(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword!");
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        loginPage.clickLogin();
        wait.until(ExpectedConditions.urlContains("/secure"));
        String actualMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();
        Assert.assertTrue(actualMessage.contains("You logged into a secure area!"),
                "Valid login failed!");
    }

    @Test
    public void invalidUsernameTest() {
        driver.get(baseUrl + "login");
        InternetLoginPage loginPage = new InternetLoginPage(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        loginPage.login("wronguser", "SuperSecretPassword!");
        String actualMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();
        Assert.assertTrue(actualMessage.contains("Your username is invalid!"),
                "Invalid username message not displayed!");
    }

    @Test
    public void invalidPasswordTest() {
        driver.get(baseUrl + "login");
        InternetLoginPage loginPage = new InternetLoginPage(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        loginPage.login("tomsmith", "wrongpassword");
        String actualMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();
        Assert.assertTrue(actualMessage.contains("Your password is invalid!"),
                "Invalid password message not displayed!");
    }

    @Test
    public void logoutTest() {
        driver.get(baseUrl + "login");
        InternetLoginPage loginPage = new InternetLoginPage(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        loginPage.login("tomsmith", "SuperSecretPassword!");
        wait.until(ExpectedConditions.urlContains("/secure"));
        By logoutButton = By.cssSelector("a[href='/logout']");
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        wait.until(ExpectedConditions.urlContains("/login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "Logout failed!");
    }

    @Test
    public void checkboxTest() {
        driver.get(baseUrl + "checkboxes");
        InternetCheckboxPage checkboxPage = new InternetCheckboxPage(driver);
        By checkboxes = By.cssSelector("#checkboxes input[type='checkbox']");
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(checkboxes));
        Assert.assertFalse(checkboxPage.isCheckboxSelected(0));
        Assert.assertTrue(checkboxPage.isCheckboxSelected(1));
        checkboxPage.clickCheckbox(0);
        Assert.assertTrue(checkboxPage.isCheckboxSelected(0));
        checkboxPage.clickCheckbox(1);
        Assert.assertFalse(checkboxPage.isCheckboxSelected(1));
    }

    @Test
    public void dropdownTest() {
        driver.get(baseUrl + "dropdown");
        InternetDropdownPage dropdownPage = new InternetDropdownPage(driver);
        By dropdown = By.id("dropdown");
        wait.until(ExpectedConditions.elementToBeClickable(dropdown));
        dropdownPage.selectOption("Option 1");
        Assert.assertEquals(dropdownPage.getSelectedOption(), "Option 1");
        dropdownPage.selectOption("Option 2");
        Assert.assertEquals(dropdownPage.getSelectedOption(), "Option 2");
    }

    @Test
    public void addElementTest() {
        driver.get(baseUrl + "add_remove_elements/");
        InternetAddRemovePage page = new InternetAddRemovePage(driver);
        By addButton = By.xpath("//button[text()='Add Element']");
        wait.until(ExpectedConditions.elementToBeClickable(addButton));
        page.clickAddElement();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("added-manually")));
        Assert.assertEquals(page.getDeleteButtonCount(), 1);
    }

    @Test
    public void deleteElementTest() {
        driver.get(baseUrl + "add_remove_elements/");
        InternetAddRemovePage page = new InternetAddRemovePage(driver);
        By addButton = By.xpath("//button[text()='Add Element']");
        wait.until(ExpectedConditions.elementToBeClickable(addButton));
        page.clickAddElement();
        By deleteButton = By.className("added-manually");
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton));
        page.clickDeleteElement();wait.until(ExpectedConditions.numberOfElementsToBe(deleteButton, 0));
        Assert.assertEquals(page.getDeleteButtonCount(), 0);
    }

    @Test
    public void dynamicLoadingTest() {
        driver.get(baseUrl + "dynamic_loading/1");
        InternetDynamicLoadingPage page = new InternetDynamicLoadingPage(driver);
        By startButton = By.cssSelector("#start button");
        wait.until(ExpectedConditions.elementToBeClickable(startButton));
        page.clickStart();
        String actualText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("finish"))).getText();
        Assert.assertEquals(actualText, "Hello World!");
    }

    @Test
    public void javaScriptAlertTest() {
        driver.get(baseUrl + "javascript_alerts");
        InternetAlertsPage page = new InternetAlertsPage(driver);
        page.clickAlert();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(alert.getText(), "I am a JS Alert");
        alert.accept();
        wait.until(ExpectedConditions.textToBe(By.id("result"), "You successfully clicked an alert"));
        Assert.assertEquals(page.getResultText(), "You successfully clicked an alert");
    }

    @Test
    public void javaScriptConfirmTest() {
        driver.get(baseUrl + "javascript_alerts");
        InternetAlertsPage page = new InternetAlertsPage(driver);
        page.clickConfirm();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
        wait.until(ExpectedConditions.textToBe(By.id("result"), "You clicked: Cancel"));
        Assert.assertEquals(page.getResultText(), "You clicked: Cancel");
    }
    @Test
    public void javaScriptPromptTest() {
        driver.get(baseUrl + "javascript_alerts");
        InternetAlertsPage page = new InternetAlertsPage(driver);
        page.clickPrompt();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys("Kavitha");
        alert.accept();
        wait.until(ExpectedConditions.textToBe(By.id("result"), "You entered: Kavitha"));
        Assert.assertEquals(page.getResultText(), "You entered: Kavitha");
    }
}


