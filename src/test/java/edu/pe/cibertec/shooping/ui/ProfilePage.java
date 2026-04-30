package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ProfilePage {

    public static final Target PROFILE_MENU = Target
            .the("menu de usuario")
            .located(AppiumBy.xpath("//android.widget.TextView[@text='Perfil']"));

    public static final Target LOGOUT_BUTTON = Target
            .the("boton cerrar sesion")
            .located(AppiumBy.xpath("//android.widget.TextView[contains(@text,'Cerrar')]"));

    public static final Target USERNAME_LABEL = Target
            .the("nombre de usuario")
            .located(AppiumBy.xpath("//android.widget.TextView"));

}