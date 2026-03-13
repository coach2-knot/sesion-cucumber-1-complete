# Cucumber BDD Sesión 7

## Descripción

Este proyecto es la **versión resuelta** del ejercicio de automatización con Cucumber y SauceDemo. Todos los TODOs han sido completados con código funcional y listo para ejecutar.

## Estructura del Proyecto

```
proyecto_cucumber/
├── src/
│   └── test/
│       ├── java/com/knotacademy/qc/cucumber/
│       │   ├── context/          # ScenarioContext para compartir estado
│       │   ├── pages/            # Page Objects (BasePage, LoginPage, InventoryPage, CartPage)
│       │   ├── runner/           # CucumberRunner
│       │   └── steps/            # Step Definitions (Hooks, LoginSteps, CartSteps)
│       └── resources/features/   # Archivos .feature (login.feature, cart.feature)
└── pom.xml                       # Configuración Maven
```

## Características Implementadas

### ✅ Hooks.java

- Inicialización de WebDriver con ChromeOptions
- Configuración de WebDriverWait (10 segundos)
- Captura de screenshots en caso de fallos
- Limpieza de recursos después de cada escenario

### ✅ LoginSteps.java

- Login exitoso con credenciales válidas
- Manejo de errores de autenticación
- Validación de presencia de usuarios bloqueados

### ✅ CartSteps.java

- Login automatizado
- Agregar productos al carrito (Backpack, Bike Light)
- Verificación de cantidad de productos
- Navegación al carrito de compras

### ✅ Feature Files

- **login.feature**: 3 escenarios (login exitoso, password incorrecto, usuario bloqueado)
- **cart.feature**: 3 escenarios con Background (agregar producto, verificar en carrito, múltiples productos)

## Dependencias

- Selenium WebDriver 4.28.1
- Cucumber 7.20.1
- JUnit 5.11.4
- WebDriverManager 5.9.2

## Ejecución

```bash
# Ejecutar todos los tests
mvn clean test

# Ejecutar solo tests con tag @smoke
mvn clean test -Dcucumber.filter.tags="@smoke"

# Ejecutar con reporte HTML
mvn clean test
# Ver reporte en: target/cucumber-report.html
```
