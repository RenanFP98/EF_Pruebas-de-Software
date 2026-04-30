package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ScreenPlayCatalogPage {

    public static final Target PRODUCT_LIST = Target
            .the("lista de productos")
            .located(AppiumBy.xpath("//android.widget.TextView"));

    public static final Target SEARCH_FIELD = Target
            .the("campo de busqueda")
            .located(AppiumBy.xpath("//android.widget.EditText"));

    public static Target category(String category) {
        return Target
                .the("categoria " + category)
                .located(AppiumBy.xpath("//android.widget.TextView[@text='" + category + "']"));
    }

    public static Target product(String productName) {
        return Target
                .the("producto " + productName)
                .located(AppiumBy.xpath("//android.widget.TextView[contains(@text,'" + productName + "')]"));
    }
}