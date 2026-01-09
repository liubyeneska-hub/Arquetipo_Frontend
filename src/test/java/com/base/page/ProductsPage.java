package com.base.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductsPage extends basePage {

    private By productsList = By.cssSelector(".inventory_list");
    private By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartButton = By.cssSelector(".shopping_cart_link");

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductsListVisible() {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(productsList)).isDisplayed();
    }

    // Agregar Sauce Labs Backpack al carrito
    public void addToCart() {
        WebElement btn = getWait().until(ExpectedConditions.presenceOfElementLocated(addToCartButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        getWait().until(ExpectedConditions.elementToBeClickable(btn)).click();
    }

    // Ir al carrito
    public void goToCart() {
        WebElement btn = getWait().until(ExpectedConditions.elementToBeClickable(cartButton));
        btn.click();
    }
}
