package com.ct.mobile.view;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;

public class CartView {

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/productTV\"]")
    public static By titleCart;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/noTV\"]")
    public static By quantity;

}
