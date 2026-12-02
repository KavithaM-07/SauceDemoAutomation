package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InternetCheckboxPage {
    WebDriver driver;

    By checkboxes = By.cssSelector("#checkboxes input[type='checkbox']");

    public InternetCheckboxPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getCheckboxes() {
        return driver.findElements(checkboxes);
    }

    public void clickCheckbox(int index) {
        getCheckboxes().get(index).click();
    }

    public boolean isCheckboxSelected(int index) {
        return getCheckboxes().get(index).isSelected();
    }
}
