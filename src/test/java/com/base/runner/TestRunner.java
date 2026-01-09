package com.base.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",   // Ruta donde están tus .feature
        glue = "com.base.steps",                    // Paquete donde están tus Steps
        plugin = {
                "pretty",                               // Salida legible en consola
                "html:target/cucumber-reports.html",    // Reporte HTML
                "json:target/cucumber.json"             // Reporte JSON
        },
        monochrome = true,                          // Consola más limpia
        tags = "@FlujoCompra"                       // Puedes usar tags para filtrar escenarios
)
public class TestRunner {
    // No necesita código, Cucumber se encarga de todo
}