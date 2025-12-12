package com.ct.mobile.step;

import com.ct.mobile.view.ProductView;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductSteps {
    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public ProductSteps(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addQuantity(int quantity) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ProductView.addQuantityButton));
        WebElement addButton = this.driver.findElement(ProductView.addQuantityButton);
        if (quantity > 1) {
            for (int i = 1; i < quantity; i++) {
                addButton.click();
            }
        }
    }

    public int getQuantity() {
        String quantity = this.driver.findElement(ProductView.quantity).getText();
        return Integer.parseInt(quantity);
    }

    public void addToCart() {
        this.driver.findElement(ProductView.addCartButton).click();
    }

    public void goToCart() {
        this.driver.findElement(ProductView.cartButton).click();
    }
}
