package com.ct.mobile.step;

import com.ct.mobile.view.MainView;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainSteps {
    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public MainSteps(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(MainView.productLabel));
        return this.driver.findElement(MainView.productLabel).getText();
    }

    public boolean isProductListDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(MainView.productLabel));
        WebElement productList = this.driver.findElement(MainView.productList);
        return productList.isDisplayed();
    }

    public void selectProduct(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(MainView.productList));
        String xpathProduct = String.format("//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/titleTV\" and @text=\"%s\"]", productName);
        By element = By.xpath(xpathProduct);
        this.driver.findElement(element).click();
    }

}
