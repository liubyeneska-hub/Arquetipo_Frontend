package com.base.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class metodosGenericos {
    protected WebDriver driver;
    private static WebDriverWait wait;

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public static WebDriverWait getWait() {
        return wait;
    }

    public static void setWait(WebDriverWait wait) {
        metodosGenericos.wait = wait;
    }

    public metodosGenericos(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement buscarElementoWeb(By elementoWeb) {
        return driver.findElement(elementoWeb);
    }

    public List<WebElement> buscarElementosWeb(By elementosWeb) {
        return driver.findElements(elementosWeb);
    }

    public metodosGenericos(){};

    public WebDriver conexionDriver(String browser, String ruta, String propertyDriver) {
        if (browser.equalsIgnoreCase("chrome")) {
            System.setProperty(propertyDriver, ruta);
            this.driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            System.setProperty(propertyDriver, ruta);
            this.driver = new EdgeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            System.setProperty(propertyDriver, ruta);
            this.driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("safari")) {
            System.setProperty(propertyDriver, ruta);
            this.driver = new SafariDriver();
        } else {
            System.err.println("driver no definido");
        } return this.driver;
    }

    public void cargarSitio (String url) {
        this.driver.get(url);
    }

    public WebElement esperaExplicita(By localizador) {
        wait = new WebDriverWait(this.driver, Duration.ofSeconds(30));
        return wait.until(ExpectedConditions.presenceOfElementLocated(localizador));
    }

    public void esperarXSegundos(int segundos) {
        int milisegundos = segundos * 1000;
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException i) {
            throw new RuntimeException(i);
        }
    }

    public By click(By boton) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.driver.findElement(boton).click();
        return boton;
    }

    public By agregarTexto (By textBox, String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("El texto no puede ser nulo o vacio");
        }
        driver.findElement(textBox).sendKeys(texto);
        return textBox;
    }


    public void cerrarBrowser() {
        this.driver.close();
    }

    public void maximizarBrowser() {
        this.driver.manage().window().maximize();
    }

    public String obtenerTexto(By localizador) {
        return this.driver.findElement(localizador).getText();
    }

    public String obtenerAtributoWeb (By localizaodr, String atributo) {
        return this.driver.findElement(localizaodr).getAttribute(atributo);
    }

    public void scroller(WebDriver driver, int horizontal, int vertical) {
        /*
        Horizontal
            Valor positivo desplaza hacia la derecha
            Valor negativo desplzada jacia la izquierda
         */
        /*
        Vertical
            Valor positivo desplaza hacia abajo
            Valor negativo desplaza hacia arriba
         */
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollby(" + horizontal + ", " + vertical + ");");
    }

    public String obtenerUrl(){
        return driver.getCurrentUrl();
    }

}