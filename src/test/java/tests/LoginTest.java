package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SauceDemoCartPage;
import pages.SauceDemoLoginPage;
import pages.SauceDemoProductsPage;

import java.util.List;

import static org.testng.Assert.*;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage= new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        String currentUrl = driver.getCurrentUrl();
        assertNotNull(currentUrl, "Current URL is null!");
        assertTrue(
                currentUrl.contains("inventory"), "Login was not successful!");
    }

    @Test
    public void invalidPasswordTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage= new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("Wrong_user");
        loginPage.clickLogin();
        String errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("error-message-container"))).getText();
        assertTrue(errorMessage.contains("Username and password do not match"), "Expected login error message was not displayed!");
    }

    @Test
    public void addToCartTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        productsPage.addBackpackToCart();
        String cartCount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge"))).getText();
        assertEquals(cartCount, "1");
        System.out.println("Add to cart test passed");
    }

    @Test
    public void removeFromCartTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        productsPage.addBackpackToCart();
        SauceDemoCartPage cartPage = new SauceDemoCartPage(driver);
        cartPage.openCart();
        WebElement removeButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("remove-sauce-labs-backpack")));
        removeButton.click();
        boolean itemRemoved = wait.until(ExpectedConditions.invisibilityOfElementLocated(
                        By.className("cart_item")));
        Assert.assertTrue(itemRemoved,
                "Product was not removed!");
        boolean badgeRemoved = wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.className("shopping_cart_badge")));
        Assert.assertTrue(badgeRemoved,
                "Cart badge is still displayed!");
        System.out.println("Remove from cart test passed!");

    }

    @Test
    public void verifyCartContentTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("title")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        productsPage.addBackpackToCart();
        SauceDemoCartPage cartPage = new SauceDemoCartPage(driver);
        cartPage.openCart();
        String productName = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.className("inventory_item_name"))).getText();
        assertEquals(productName, "Sauce Labs Backpack",
                "Incorrect product displayed in cart!");
        String quantity = cartPage.getProductQuantity();
        assertEquals(quantity, "1",
                "Product quantity is incorrect!");
        System.out.println("Product Quantity: " + quantity);
    }

    @Test
    public void logOutTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn")));
        menuButton.click();
        WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link")));
        logoutButton.click();
        boolean loginButtonDisplayed = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button"))).isDisplayed();
        Assert.assertTrue(loginButtonDisplayed,
                "Logout failed! Login page is not displayed.");
    }

    @Test
    public void sortPriceLowToHigh() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("title")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        productsPage.sortProducts("Price (low to high)");
        List<WebElement> prices = productsPage.getProductPrices();
        double firstPrice = Double.parseDouble(
                prices.get(0).getText().replace("$", ""));
        double secondPrice = Double.parseDouble(
                prices.get(1).getText().replace("$", ""));
        assertTrue(firstPrice <= secondPrice,
                "Products are not sorted from low to high!");
    }
    @Test
    public void sortPriceHighToLowTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        productsPage.sortProducts("Price (high to low)");
        List<WebElement> prices = productsPage.getProductPrices();
        double firstPrice = Double.parseDouble(prices.get(0).getText().replace("$", ""));
        double secondPrice = Double.parseDouble(prices.get(1).getText().replace("$", ""));
        assertTrue(firstPrice >= secondPrice,
                "Products are not sorted from High to Low!");

    }

    @Test
    public void sortNameAToZTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        productsPage.sortProducts("Name (A to Z)");
        List<WebElement> names = productsPage.getProductNames();
        String firstName = names.get(0).getText();
        String secondName = names.get(1).getText();
        assertTrue(firstName.compareTo(secondName) <= 0,
                "Products are not sorted from A to Z!");
    }
    @Test
    public void sortNameZToATest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        productsPage.sortProducts("Name (Z to A)");
        List<WebElement> names = productsPage.getProductNames();
        String firstName = names.get(0).getText();
        String secondName = names.get(1).getText();
        assertTrue(firstName.compareTo(secondName) >= 0,
                "Products are not sorted from Z to A!");
    }

    @Test
    public void verifyProductCountTest(){
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        int productCount = productsPage.getProductCount();
        assertEquals(productCount, 6,
                "Expected 6 products, but count is different!");
    }
    @Test
    public void verifyProductNamesTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        List<WebElement> names = productsPage.getProductNames();
        for (WebElement name : names) {
            String productName = name.getText();
            assertFalse(productName.isEmpty(),
                    "Product name is empty!");
            System.out.println("Product Name: " + productName);
        }
    }
    @Test
    public void verifyProductPricesTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container")));
        SauceDemoProductsPage productsPage =new SauceDemoProductsPage(driver);
        List<WebElement> prices = productsPage.getProductPrices();
        for (WebElement price : prices) {
            String productPrice = price.getText();
            assertFalse(productPrice.isEmpty(),
                    "Product price is empty!");
            System.out.println("Product Price: " + productPrice);
        }
    }

    @Test
    public void verifyProductDescriptionsTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        List<WebElement> descriptions = productsPage.getProductDescriptions();
        for (WebElement description : descriptions) {
            String productDescription = description.getText();
            assertFalse(productDescription.isEmpty(),
                    "Product description is empty!");
            System.out.println("Product Description: " + productDescription);
        }
    }
    @Test
    public void verifyProductDetailsTest() {
        driver.get("https://www.saucedemo.com");
        SauceDemoLoginPage loginPage = new SauceDemoLoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container")));
        SauceDemoProductsPage productsPage = new SauceDemoProductsPage(driver);
        productsPage.clickBackpackName();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_details")));
        String productName = driver.findElement(By.className("inventory_details_name")).getText();
        Assert.assertEquals(productName, "Sauce Labs Backpack",
                "Incorrect product details page!");
    }
    }






