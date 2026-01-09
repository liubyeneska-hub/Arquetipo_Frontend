package com.base.steps;

import com.base.page.CartPage;
import com.base.page.ProductsPage;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.junit.Assert.assertTrue;

public class CartSteps {

    CartPage cartPage = new CartPage();
    ProductsPage productsPage = new ProductsPage();

    @When("Voy al carrito")
    public void voyAlCarrito() {
        productsPage.goToCart();
    }

    @Then("Valido que el producto {string} está en el carrito")
    public void validoProductoEnCarrito(String producto) {
        assertTrue(cartPage.isProductInCart(producto));
    }

    @When("Procedo al checkout")
    public void procedoAlCheckout() {
        cartPage.goToCheckout();
    }
}