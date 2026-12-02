package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceDemoCartPage {

    WebDriver driver;

    // Locators
    By cartIcon = By.className("shopping_cart_link");
    By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    By cartProductName = By.className("inventory_item_name");
    By cartQuantity = By.className("cart_quantity");

    // Constructor
    public SauceDemoCartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Open cart
    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    // Remove backpack
    public void removeBackpack() {
        driver.findElement(removeBackpackButton).click();
    }

    // Get product name
    public String getProductName() {
        return driver.findElement(cartProductName).getText();
    }

    // Get product quantity
    public String getProductQuantity() {
        return driver.findElement(cartQuantity).getText();
    }
}

