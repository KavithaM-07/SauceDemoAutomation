package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InternetAddRemovePage {
    WebDriver driver;

    By addButton = By.xpath("//button[text()='Add Element']");
    By deleteButtons = By.className("added-manually");

    public InternetAddRemovePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAddElement() {
        driver.findElement(addButton).click();
    }

    public void clickDeleteElement() {
        driver.findElement(deleteButtons).click();
    }

    public List<WebElement> getDeleteButtons() {
        return driver.findElements(deleteButtons);
    }

    public int getDeleteButtonCount() {
        return getDeleteButtons().size();
    }
}
