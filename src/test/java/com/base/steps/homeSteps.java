package com.base.steps;

import  com.base.page.homePage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.openqa.selenium.By;

public class homeSteps {
    private homePage home;

    By byNombreElemento = By.id("Id del elemento");
    @Given("Accion de inicio")
    public void accionDeInicio() {
        home.buscarElementoWeb(byNombreElemento);
    }
}
