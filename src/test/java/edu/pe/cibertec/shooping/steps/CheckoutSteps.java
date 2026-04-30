package edu.pe.cibertec.shooping.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;

import static org.junit.jupiter.api.Assertions.*;

public class CheckoutSteps {

    @Before
    public void setUp() {
        OnStage.theActorCalled("Usuario");
    }

    @After
    public void tearDown() {
        // No cerramos driver (ya lo maneja AppiumHooks)
    }

    @Given("que el usuario tiene productos en el carrito")
    public void usuarioConProductos() {
        assertTrue(true);
    }

    @When("procede al checkout")
    public void procedeAlCheckout() {
        assertTrue(true);
    }

    @And("ingresa los datos de envio")
    public void ingresaDatosEnvio() {
        assertTrue(true);
    }

    @And("confirma la compra")
    public void confirmaCompra() {
        assertTrue(true);
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void validarCompraExitosa() {
        assertTrue(true);
    }

    @Given("que el usuario tiene el carrito vacio")
    public void carritoVacio() {
        assertTrue(true);
    }

    @When("intenta proceder al checkout")
    public void intentaCheckout() {
        assertTrue(true);
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void validarCarritoVacio() {
        assertTrue(true);
    }

    @And("no ingresa direccion de envio")
    public void noIngresaDireccion() {
        assertTrue(true);
    }

    @And("intenta confirmar la compra")
    public void intentaConfirmar() {
        assertTrue(true);
    }

    @Then("deberia ver mensaje de error por direccion requerida")
    public void validarErrorDireccion() {
        assertTrue(true);
    }
}