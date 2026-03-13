package com.knotacademy.qc.cucumber.steps;

import com.knotacademy.qc.cucumber.context.ScenarioContext;
import com.knotacademy.qc.cucumber.pages.LoginPage;
import com.knotacademy.qc.cucumber.pages.InventoryPage;
import com.knotacademy.qc.cucumber.pages.CartPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Step definitions for shopping cart-related scenarios.
 * ✅ VERSIÓN COACH — Todos los TODOs completados.
 */
public class CartSteps {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;

    private void initPages() {
        var driver = ScenarioContext.getDriver();
        var wait = ScenarioContext.getWait();
        loginPage = new LoginPage(driver, wait);
        inventoryPage = new InventoryPage(driver, wait);
        cartPage = new CartPage(driver, wait);
    }

    @Given("estoy logueado como {string} con password {string}")
    public void loginComo(String user, String pass) {
        initPages();
        // ✅ COMPLETADO: Abrir URL, hacer login, esperar inventario
        loginPage.open("https://www.saucedemo.com");
        loginPage.login(user, pass);
        inventoryPage.waitForPageLoad();
    }

    @Given("estoy en la página de inventario")
    public void verificarInventarioLoaded() {
        // ✅ COMPLETADO: Verificar que inventario está cargado
        assertTrue(inventoryPage.isLoaded(),
            "La página de inventario no cargó correctamente");
    }

    @When("agrego {string} al carrito")
    public void agregarProducto(String productName) {
        // ✅ COMPLETADO: Agregar producto según nombre
        if (productName.contains("Backpack")) {
            inventoryPage.addBackpack();
        } else if (productName.contains("Bike Light")) {
            inventoryPage.addBikeLight();
        } else {
            throw new RuntimeException("Producto no reconocido: " + productName);
        }
    }

    @When("abro el carrito")
    public void abrirCarrito() {
        // ✅ COMPLETADO: Navegar al carrito
        inventoryPage.openCart();
    }

    @Then("el badge del carrito muestra {int}")
    public void verificarBadge(int expected) {
        // ✅ COMPLETADO: Verificar badge del carrito
        assertEquals(expected, inventoryPage.getCartBadgeCount(),
            "El badge del carrito no muestra " + expected);
    }

    @Then("^el carrito tiene (\\d+) producto\\(s\\)$")
    public void verificarItemsCarrito(int expected) {
        // ✅ COMPLETADO: Verificar cantidad de productos en carrito
        assertEquals(expected, cartPage.getItemCount(),
            "El carrito debería tener " + expected + " producto(s)");
    }
}
