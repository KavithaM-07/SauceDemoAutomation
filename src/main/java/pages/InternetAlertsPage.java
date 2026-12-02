package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InternetAlertsPage {
    WebDriver driver;

    By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
    By jsConfirmButton = By.xpath("//button[text()='Click for JS Confirm']");
    By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
    By resultText = By.id("result");

    public InternetAlertsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAlert() {
        driver.findElement(jsAlertButton).click();
    }

    public void clickConfirm() {
        driver.findElement(jsConfirmButton).click();
    }

    public void clickPrompt() {
        driver.findElement(jsPromptButton).click();
    }

    public String getResultText() {
        return driver.findElement(resultText).getText();
    }
}
