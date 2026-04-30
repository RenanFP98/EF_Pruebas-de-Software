package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ShippingPage {

    public static final Target ADDRESS_FIELD = Target
            .the("campo direccion")
            .located(AppiumBy.xpath("//android.widget.EditText"));

    public static final Target SAVE_BUTTON = Target
            .the("boton guardar direccion")
            .located(AppiumBy.xpath("//android.widget.Button"));
}