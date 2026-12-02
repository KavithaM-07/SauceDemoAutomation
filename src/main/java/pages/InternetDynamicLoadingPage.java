package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InternetDynamicLoadingPage {

    WebDriver driver;

    By startButton = By.cssSelector("#start button");
    By finishText = By.id("finish");

    public InternetDynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickStart() {
        driver.findElement(startButton).click();
    }

    public String getFinishText() {
        return driver.findElement(finishText).getText();
    }
}
