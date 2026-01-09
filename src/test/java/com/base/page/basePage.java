package com.base.page;

import com.base.driver.driverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class basePage {
    protected WebDriver driver;

    public basePage() {
        this.driver = driverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }
}