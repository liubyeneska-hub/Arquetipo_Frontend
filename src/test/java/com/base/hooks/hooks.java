package com.base.hooks;

import com.base.driver.driverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {

    @Before
    public void setUp() {
        // Inicializa el driver antes de cada escenario
        driverFactory.getDriver().get("https://www.saucedemo.com/");
    }

    @After
    public void tearDown() {
        // Cierra el driver después de cada escenario
        driverFactory.quitDriver();
    }
}