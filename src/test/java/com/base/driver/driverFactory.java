package com.base.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class driverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            // Ruta al ejecutable de GeckoDriver
            System.setProperty("webdriver.gecko.driver", "C:\\DRIVERS\\geckodriver.exe");

            // Opciones de Firefox indicando la ruta al binario
            FirefoxOptions options = new FirefoxOptions();
            options.setBinary("C:\\Users\\daniela.ventura_amar\\AppData\\Local\\Mozilla Firefox\\firefox.exe");

            driver = new FirefoxDriver(options);
            driver.manage().window().maximize();
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}