package com.ct.mobile.step;

import com.ct.mobile.view.CartView;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartSteps {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public CartSteps(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CartView.titleCart));
        return this.driver.findElement(CartView.titleCart).getText();
    }

    public int getQuantity() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CartView.titleCart));
        String quantity = this.driver.findElement(CartView.titleCart).getText();
        return Integer.parseInt(quantity);
    }
}
