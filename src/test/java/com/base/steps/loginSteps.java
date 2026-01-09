package com.base.steps;

import com.base.page.loginPage;
import com.base.page.ProductsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.junit.Assert.assertTrue;

public class loginSteps {   // coincide con el archivo loginSteps.java

    loginPage loginPage = new loginPage();   // coincide con tu clase loginPage.java
    ProductsPage productsPage = new ProductsPage();

    @Given("Ingreso a la url {string}")
    public void ingresoUrl(String url) {
        loginPage.navigateTo(url);
    }

    @When("Inicio sesión con usuario {string} y contraseña {string}")
    public void inicioSesion(String usuario, String clave) {
        loginPage.login(usuario, clave);
    }

    @Then("Valido que la lista de productos está visible")
    public void validoListaProductos() {
        assertTrue(productsPage.isProductsListVisible());
    }
}