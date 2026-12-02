package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SauceDemoProductsPage {
    WebDriver driver;
    // Locators
    By productContainer = By.id("inventory_container");
    By productNames = By.className("inventory_item_name");
    By productPrices = By.className("inventory_item_price");
    By backpackAddToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");
    By sortDropdown = By.className("product_sort_container");
    By productDescriptions = By.className("inventory_item_description");
    By productItems = By.className("inventory_item");
    By backpackName = By.id("item_4_title_link");
    // Constructor
    public SauceDemoProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get product count
    public int getProductCount() {
        return driver.findElements(productItems).size();
    }

    // Get product names
    public List<WebElement> getProductNames() {
        return driver.findElements(productNames);
    }

    // Get product prices
    public List<WebElement> getProductPrices() {
        return driver.findElements(productPrices);
    }

    // Get product descriptions
    public List<WebElement> getProductDescriptions() {
        return driver.findElements(productDescriptions);
    }


    // Add backpack to cart
    public void addBackpackToCart() {
        driver.findElement(backpackAddToCartButton).click();
    }

    // Get cart count
    public String getCartCount() {
        return driver.findElement(cartBadge).getText();
    }

    // Sort products
    public void sortProducts(String option) {
        Select sort = new Select(driver.findElement(sortDropdown));
        sort.selectByVisibleText(option);
    }

    //Verify Product details
    public void clickBackpackName() {
        driver.findElement(backpackName).click();
    }
}


