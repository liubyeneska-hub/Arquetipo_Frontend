package com.base.steps;

import com.base.page.checkoutPage;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.junit.Assert.assertTrue;

public class checkoutSteps {

    checkoutPage checkoutPage = new checkoutPage();

    @When("Ingreso los datos {string} {string} {string}")
    public void ingresoLosDatos(String nombre, String apellido, String codigoPostal) {
        checkoutPage.enterCheckoutData(nombre, apellido, codigoPostal);
    }

    @When("Finalizo la compra")
    public void finalizoCompra() {
        checkoutPage.finishOrder();
    }

    @Then("Valido que aparece el mensaje {string}")
    public void validoMensajeFinal(String mensaje) {
        assertTrue(checkoutPage.isOrderSuccessful(mensaje));
    }
}