package com.knotacademy.qc.cucumber.steps;

import com.knotacademy.qc.cucumber.context.ScenarioContext;
import com.knotacademy.qc.cucumber.pages.LoginPage;
import com.knotacademy.qc.cucumber.pages.InventoryPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Step definitions for login-related scenarios.
 * ✅ VERSIÓN COACH — Todos los TODOs completados.
 */
public class LoginSteps {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    private void initPages() {
        var driver = ScenarioContext.getDriver();
        var wait = ScenarioContext.getWait();
        loginPage = new LoginPage(driver, wait);
        inventoryPage = new InventoryPage(driver, wait);
    }

    @Given("estoy en la página de login")
    public void navegarALogin() {
        initPages();
        // ✅ COMPLETADO: Navegar a la URL de SauceDemo
        loginPage.open("https://www.saucedemo.com");
    }

    @When("ingreso usuario {string}")
    public void ingresarUsuario(String username) {
        // ✅ COMPLETADO: Escribir el username
        loginPage.enterUsername(username);
    }

    @When("ingreso password {string}")
    public void ingresarPassword(String password) {
        // ✅ COMPLETADO: Escribir el password
        loginPage.enterPassword(password);
    }

    @When("hago click en el botón Login")
    public void clickLogin() {
        // ✅ COMPLETADO: Click en botón login
        loginPage.clickLogin();
    }

    @Then("debo ver la página de inventario")
    public void verificarInventario() {
        // ✅ COMPLETADO: Verificar URL contiene "inventory"
        String currentUrl = ScenarioContext.getDriver().getCurrentUrl();
        assertTrue(currentUrl.contains("inventory"),
            "La URL debería contener 'inventory' pero es: " + currentUrl);
    }

    @Then("debo ver error con mensaje {string}")
    public void verificarError(String expectedError) {
        // ✅ COMPLETADO: Verificar mensaje de error
        String actualError = loginPage.getErrorMessage();
        assertTrue(actualError.contains(expectedError),
            "El error debería contener '" + expectedError + "' pero dice: " + actualError);
    }
}
