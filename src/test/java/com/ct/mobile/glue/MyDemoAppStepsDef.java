package com.ct.mobile.glue;

import com.ct.mobile.config.MobileDriverManager;
import com.ct.mobile.step.CartSteps;
import com.ct.mobile.step.MainSteps;
import com.ct.mobile.step.ProductSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class MyDemoAppStepsDef {
    private AppiumDriver driver;
    private MainSteps mainSteps;
    private ProductSteps productSteps;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicaciónDeSauceLabs() {
        driver = MobileDriverManager.getDriver();
        this.mainSteps = new MainSteps(driver);
        String title = this.mainSteps.getTitle();
        Assert.assertNotNull(title);
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        Assert.assertTrue(this.mainSteps.isProductListDisplayed());
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoDelSiguienteProducto(int unit, String product) {
        this.mainSteps.selectProduct(product);
        this.productSteps = new ProductSteps(driver);
        this.productSteps.addQuantity(unit);
        Assert.assertEquals(this.productSteps.getQuantity(), unit);
        this.productSteps.addToCart();
        this.productSteps.goToCart();
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        CartSteps cartSteps = new CartSteps(driver);
        Assert.assertNotNull(cartSteps.getTitle());
        Assert.assertEquals(cartSteps.getQuantity(), this.productSteps.getQuantity());
    }
}
