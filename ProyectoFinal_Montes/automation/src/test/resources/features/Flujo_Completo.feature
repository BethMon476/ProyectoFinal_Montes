Feature: Login de usuarios en SauceDemo
  Como usuario de SauceDemo
  Quiero poder iniciar sesión con mis credenciales
  Y comprar productos de la tienda

  Scenario: Login exitoso con credenciales válidas
    Given usuario está en el login de SauceDemo
    When usuario ingresa username "standard_user"
    And usuario ingresa pass "secret_sauce"
    And usuario hace click en login
    Then usuario accede a la página de inventario
    And el título es "Products"

  Scenario: Añadir 4 productos, verificar y remover 2 del carrito
    Given el usuario está logueado como "standard_user"
    When usuario añade "Sauce Labs Backpack" al carrito
    And usuario añade "Sauce Labs Bike Light" al carrito
    And usuario añade "Sauce Labs Bolt T-Shirt" al carrito
    And usuario añade "Sauce Labs Fleece Jacket" al carrito
    Then el contador del carrito dice "4"
    When usuario hace click al carrito
    Then está en el carrito
    And hay "4" productos
    When usuario quita "Sauce Labs Backpack" del carrito
    And usuario quita "Sauce Labs Bike Light" del carrito
    Then hay "2" productos

  Scenario: Flujo E2E de SauceDemo
    Given usuario está en el login de SauceDemo
    When usuario ingresa username "standard_user"
    And usuario ingresa pass "secret_sauce"
    And usuario hace click en login
    Then usuario accede a la página de inventario
    And el título es "Products"
    When usuario añade "Sauce Labs Backpack" al carrito
    And usuario añade "Sauce Labs Bike Light" al carrito
    And usuario añade "Sauce Labs Bolt T-Shirt" al carrito
    And usuario añade "Sauce Labs Fleece Jacket" al carrito
    And usuario añade "Sauce Labs Onesie" al carrito
    And usuario añade "Red T-Shirt" al carrito
    When usuario hace click al carrito
    Then está en el carrito
    When usuario hace click a Checkout
    Then usuario ve el Checkout
    When usuario rellena el formulario con nombre "Andrea" apellido "Montes" y código "1111"
    And usuario hace click a Continue
    And usuario hace click a Finish
    Then aparece el mensaje de confirmación
    When usuario hace click a Back Home
    Then usuario accede a la página de inventario
    When usuario da click al menu
    And usuario da click a logout
    Then usuario regresa al login de SauceDemo