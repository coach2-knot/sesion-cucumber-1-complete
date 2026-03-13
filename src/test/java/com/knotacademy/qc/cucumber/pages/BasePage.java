package com.knotacademy.qc.cucumber.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

/**
 * Abstract base class for all Page Objects.
 * Provides common methods for interacting with web elements.
 */
public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    /**
     * Wait for an element to be visible and return it.
     */
    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for an element to be clickable and return it.
     */
    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Wait for all elements matching the locator to be visible.
     */
    protected List<WebElement> visibleAll(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /**
     * Click on an element after waiting for it to be clickable.
     */
    protected void click(By locator) {
        clickable(locator).click();
    }

    /**
     * Type text into an element after ensuring it's visible.
     */
    protected void type(By locator, String text) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get the text content of an element.
     */
    protected String text(By locator) {
        return visible(locator).getText();
    }

    /**
     * Check if an element is visible on the page.
     */
    protected boolean isVisible(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Count the number of elements matching the locator.
     */
    protected int countElements(By locator) {
        return driver.findElements(locator).size();
    }

    /**
     * Select an option from a dropdown by visible text.
     */
    protected void selectByVisibleText(By locator, String text) {
        Select select = new Select(visible(locator));
        select.selectByVisibleText(text);
    }

    /**
     * Select an option from a dropdown by value attribute.
     */
    protected void selectByValue(By locator, String value) {
        Select select = new Select(visible(locator));
        select.selectByValue(value);
    }

    /**
     * Scroll an element into view.
     */
    protected void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Scroll to the bottom of the page.
     */
    protected void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    /**
     * Switch to a frame by its locator.
     */
    protected void switchToFrame(By locator) {
        driver.switchTo().frame(driver.findElement(locator));
    }

    /**
     * Switch to the default content (exit iframe).
     */
    protected void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    /**
     * Click using JavaScript (useful for elements that are not clickable normally).
     */
    protected void jsClick(By locator) {
        WebElement element = visible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    /**
     * Get the current URL.
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Get the page title.
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }
}
