package com.knotacademy.qc.cucumber.steps;

import com.knotacademy.qc.cucumber.context.ScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Hooks for setting up and tearing down the WebDriver for each scenario.
 * ✅ VERSIÓN COACH — Todos los TODOs completados.
 */
public class Hooks {

    @Before
    public void setUp() {
        // ✅ COMPLETADO: Crear ChromeDriver con opciones
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);

        // ✅ COMPLETADO: Crear WebDriverWait con timeout de 10 segundos
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ✅ COMPLETADO: Guardar driver y wait en ScenarioContext
        ScenarioContext.setDriver(driver);
        ScenarioContext.setWait(wait);
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = ScenarioContext.getDriver();
        if (driver != null) {
            // ✅ COMPLETADO: Si el escenario falló, capturar screenshot
            //if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
            //}
            driver.quit();
        }
        ScenarioContext.clear();
    }
}
