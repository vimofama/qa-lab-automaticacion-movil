package com.ct.mobile.view;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;

public class MainView {

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\\\"com.saucelabs.mydemoapp.android:id/productTV\\\"]")
    public static By productLabel;

    @AndroidFindBy(xpath = "//androidx.recyclerview.widget.RecyclerView[@content-desc=\"Displays all products of catalog\"]")
    public static By productList;

}
