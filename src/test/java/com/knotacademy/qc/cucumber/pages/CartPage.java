package com.knotacademy.qc.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

/**
 * Page Object for the SauceDemo Cart page.
 */
public class CartPage extends BasePage {
    // Locators
    private static final By pageTitle = By.className("title");
    private static final By cartItems = By.className("cart_item");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    /**
     * Check if the cart page is loaded.
     */
    public boolean isLoaded() {
        return isVisible(pageTitle);
    }

    /**
     * Get the number of items in the cart.
     * (Alias for getItemCount)
     */
    public int getItemsCount() {
        return getItemCount();
    }

    /**
     * Get the number of items in the cart.
     */
    public int getItemCount() {
        return countElements(cartItems);
    }

    /**
     * Get all cart item elements.
     */
    public List<WebElement> getCartItemElements() {
        return visibleAll(cartItems);
    }
}
