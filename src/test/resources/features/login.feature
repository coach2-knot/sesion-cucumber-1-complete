Feature: Login en SauceDemo
  Como usuario de SauceDemo
  Quiero iniciar sesión con mis credenciales
  Para acceder al catálogo de productos

  @smoke @login
  Scenario: Login exitoso con usuario standard
    Given estoy en la página de login
    When ingreso usuario "standard_user"
    And ingreso password "secret_sauce"
    And hago click en el botón Login
    Then debo ver la página de inventario

  @negative @login
  Scenario: Login fallido con password incorrecto
    Given estoy en la página de login
    When ingreso usuario "standard_user"
    And ingreso password "wrong_password"
    And hago click en el botón Login
    Then debo ver error con mensaje "do not match"

  @negative @login
  Scenario: Login bloqueado con locked_out_user
    Given estoy en la página de login
    When ingreso usuario "locked_out_user"
    And ingreso password "secret_sauce"
    And hago click en el botón Login
    Then debo ver error con mensaje "locked out"
