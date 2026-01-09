package com.base.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class checkoutPage extends basePage {

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By firstNameField = By.id("first-name");
    private By lastNameField  = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton   = By.id("finish");
    private By successMessage = By.cssSelector(".complete-header");

    // Ingresar datos de checkout
    public void enterCheckoutData(String firstName, String lastName, String postalCode) {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
        driver.findElement(continueButton).click();
    }

    // Finalizar compra
    public void finishOrder() {
        getWait().until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    // Validar mensaje final
    public boolean isOrderSuccessful(String expectedMessage) {
        WebElement msg = getWait().until(ExpectedConditions.visibilityOfElementLocated(successMessage));
        return msg.getText().equals(expectedMessage);
    }
}