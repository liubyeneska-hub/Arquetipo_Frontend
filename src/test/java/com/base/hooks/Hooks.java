package com.base.hooks;

import com.base.controller.propertiesController;

import com.base.utils.metodosGenericos;
import io.cucumber.java.*;

import org.openqa.selenium.*;
import org.openqa.selenium.safari.SafariDriver;

public class Hooks {
    public static WebDriver driver;
    private int stepIndex;
    private int counter = 0;
    protected propertiesController prop = new propertiesController();
    protected metodosGenericos mg = new metodosGenericos();

    public Hooks(WebDriver driver, int stepIndex, int counter) {
        this.stepIndex  = stepIndex;
        this.counter    = counter;
    }

    public Hooks(){}

    @Before
    public void setUp(Scenario scenario) {
        driver = new SafariDriver();
        mg.maximizarBrowser();
        driver.get(prop.obtenerProperties("url"));
        stepIndex = counter;
    }

    @AfterStep
    public void evidenciaCadaPaso(Scenario scenario) {
        try {
            if (driver instanceof TakesScreenshot) {
                byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                stepIndex++;
                scenario.attach(bytes, "image/png", "Step-" + stepIndex);
            }
        } catch (WebDriverException w) {
            scenario.log("No se pudo tomar evidencia en el paso " + stepIndex + ": " + w.getMessage());
        }
    }

    @After
    public void tearDown() {
        mg.cerrarBrowser();
    }
}
