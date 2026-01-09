package com.base.steps;

import com.base.page.ProductsPage;
import io.cucumber.java.en.When;

public class productsSteps {

    ProductsPage productsPage = new ProductsPage();

    @When("Lo agrego al carrito")
    public void agregoAlCarrito() {
        productsPage.addToCart();
    }
}