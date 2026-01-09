Feature: Compra de un producto en SauceDemo

  Scenario: Flujo de compra exitoso
    Given Ingreso a la url "https://www.saucedemo.com/"
    When Inicio sesión con usuario "standard_user" y contraseña "secret_sauce"
    Then Valido que la lista de productos está visible
    When Lo agrego al carrito
    And Voy al carrito
    Then Valido que el producto "Sauce Labs Backpack" está en el carrito
    When Procedo al checkout
    And Ingreso los datos "John" "Doe" "12345"
    And Finalizo la compra
    Then Valido que aparece el mensaje "Thank you for your order!"