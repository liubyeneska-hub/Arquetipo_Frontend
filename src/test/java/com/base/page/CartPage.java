package com.base.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage extends basePage {

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductInCart(String productName) {
        WebElement product = getWait().until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='cart_item']//div[@class='inventory_item_name' and normalize-space()='" + productName + "']")
        ));
        return product.isDisplayed();
    }

    public void goToCheckout() {
        WebElement btn = getWait().until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
        btn.click();
    }
}