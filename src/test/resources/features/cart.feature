@cart
Feature: Carrito de Compras SauceDemo
  Como usuario autenticado
  Quiero agregar productos al carrito
  Para poder comprarlos

  Background:
    Given estoy logueado como "standard_user" con password "secret_sauce"
    And estoy en la página de inventario

  @smoke @cart
  Scenario: Agregar un producto al carrito
    When agrego "Sauce Labs Backpack" al carrito
    Then el badge del carrito muestra 1

  @cart
  Scenario: Verificar producto en página del carrito
    When agrego "Sauce Labs Backpack" al carrito
    And abro el carrito
    Then el carrito tiene 1 producto(s)

  @cart
  Scenario: Agregar múltiples productos
    When agrego "Sauce Labs Backpack" al carrito
    And agrego "Sauce Labs Bike Light" al carrito
    Then el badge del carrito muestra 2
