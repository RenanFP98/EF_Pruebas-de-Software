package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class CheckoutPage {

    public static final Target CHECKOUT_BUTTON = Target
            .the("boton checkout")
            .located(AppiumBy.xpath("//android.widget.TextView[@text='Carrito']"));

    public static final Target CONFIRM_BUTTON = Target
            .the("boton confirmar compra")
            .located(AppiumBy.xpath("//android.widget.Button"));

    public static final Target SUCCESS_MESSAGE = Target
            .the("mensaje de compra exitosa")
            .located(AppiumBy.xpath("//android.widget.TextView[contains(@text,'exitosa')]"));

    public static final Target EMPTY_CART_MESSAGE = Target
            .the("mensaje carrito vacio")
            .located(AppiumBy.xpath("//android.widget.TextView[contains(@text,'vacío')]"));

    public static final Target ERROR_ADDRESS_MESSAGE = Target
            .the("mensaje error direccion")
            .located(AppiumBy.xpath("//android.widget.TextView[contains(@text,'direccion')]"));
}