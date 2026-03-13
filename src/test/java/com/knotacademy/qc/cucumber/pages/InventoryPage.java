package com.knotacademy.qc.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object for the SauceDemo Inventory page.
 */
public class InventoryPage extends BasePage {
    // Locators
    private static final By pageTitle = By.className("title");
    private static final By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private static final By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    private static final By addBikeLightButton = By.id("add-to-cart-sauce-labs-bike-light");
    private static final By removeBikeLightButton = By.id("remove-sauce-labs-bike-light");
    private static final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private static final By cartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    /**
     * Wait for the inventory page to load completely.
     */
    public void waitForPageLoad() {
        visible(pageTitle);
    }

    /**
     * Check if the inventory page is loaded.
     */
    public boolean isLoaded() {
        return isVisible(pageTitle);
    }

    /**
     * Add the Sauce Labs Backpack to the cart.
     */
    public void addBackpack() {
        click(addBackpackButton);
    }

    /**
     * Remove the Sauce Labs Backpack from the cart.
     */
    public void removeBackpack() {
        click(removeBackpackButton);
    }

    /**
     * Add the Sauce Labs Bike Light to the cart.
     */
    public void addBikeLight() {
        click(addBikeLightButton);
    }

    /**
     * Remove the Sauce Labs Bike Light from the cart.
     */
    public void removeBikeLight() {
        click(removeBikeLightButton);
    }

    /**
     * Get the count displayed in the cart badge.
     */
    public int getCartBadgeCount() {
        try {
            String badgeText = text(cartBadge);
            return Integer.parseInt(badgeText);
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Open the shopping cart.
     */
    public void openCart() {
        click(cartLink);
    }

    /**
     * Alias for openCart() for convenience.
     */
    public void goToCart() {
        openCart();
    }

    /**
     * Check if the cart badge is visible.
     */
    public boolean isCartBadgeVisible() {
        return isVisible(cartBadge);
    }
}
