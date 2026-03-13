package com.knotacademy.qc.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object for the SauceDemo Login page.
 */
public class LoginPage extends BasePage {
    // Locators
    private static final By usernameInput = By.id("user-name");
    private static final By passwordInput = By.name("password");
    private static final By loginButton = By.id("login-button");
    private static final By errorMessage = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    /**
     * Navigate to the login page.
     */
    public void open(String baseUrl) {
        driver.navigate().to(baseUrl);
    }

    /**
     * Perform login with username and password.
     */
    public void login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    /**
     * Type username into the username field.
     */
    public void enterUsername(String username) {
        type(usernameInput, username);
    }

    /**
     * Type password into the password field.
     */
    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    /**
     * Click the login button.
     */
    public void clickLogin() {
        click(loginButton);
    }

    /**
     * Get the error message displayed on the login page.
     */
    public String getErrorMessage() {
        return text(errorMessage);
    }

    /**
     * Check if error message is visible.
     */
    public boolean isErrorMessageVisible() {
        return isVisible(errorMessage);
    }
}
