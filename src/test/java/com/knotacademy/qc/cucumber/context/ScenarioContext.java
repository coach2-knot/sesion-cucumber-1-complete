package com.knotacademy.qc.cucumber.context;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScenarioContext {
    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();
    private static final ThreadLocal<WebDriverWait> waitThread = new ThreadLocal<>();

    public static void setDriver(WebDriver driver) {
        driverThread.set(driver);
    }

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    public static void setWait(WebDriverWait wait) {
        waitThread.set(wait);
    }

    public static WebDriverWait getWait() {
        return waitThread.get();
    }

    public static void clear() {
        driverThread.remove();
        waitThread.remove();
    }
}
