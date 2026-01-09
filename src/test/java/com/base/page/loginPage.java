package com.base.page;

import org.openqa.selenium.By;

public class loginPage extends basePage {

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton   = By.id("login-button");

    // Navegar a la URL de SauceDemo
    public void navigateTo(String url) {
        driver.get(url);
    }

    // Iniciar sesión con usuario y contraseña
    public void login(String user, String pass) {
        driver.findElement(usernameField).sendKeys(user);
        driver.findElement(passwordField).sendKeys(pass);
        driver.findElement(loginButton).click();
    }
}