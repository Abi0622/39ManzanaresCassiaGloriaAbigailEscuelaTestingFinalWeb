package stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import steps.CartSteps;

public class CartStepDefinitions {

    @Managed
    WebDriver driver;

    @Steps
    CartSteps cartSteps;


    @Cuando("agrega 1 producto al carrito")
    public void agregarUno() {
        cartSteps.agregarUnProducto();
        cartSteps.abrirCarrito();
    }

    @Cuando("agrega 2 productos al carrito")
    public void agregarDos() {
        cartSteps.agregarDosProductos();
        cartSteps.abrirCarrito();
    }

    @Dado("que agrega 1 producto al carrito")
    public void agregaUnoPrevio() {
        cartSteps.agregarUnProducto();
        cartSteps.abrirCarrito();
    }

    @Cuando("remueve el producto del carrito")
    public void removerProducto() {
        cartSteps.removerProducto();
    }

    @Entonces("el carrito debe contener {int} producto")
    public void validarCantidad(int cantidad) {
        Assert.assertTrue(cartSteps.validarCantidad(cantidad));
    }

    @Entonces("el badge debe mostrar {string}")
    public void validarBadge(String esperado) {
        Assert.assertTrue(cartSteps.validarBadge(esperado));
    }

    @Entonces("el carrito debe estar vacío")
    public void validarCarritoVacio() {
        Assert.assertTrue(cartSteps.validarCantidad(0));
    }

    @Entonces("el badge no debe mostrarse")
    public void validarBadgeNoVisible() {
        Assert.assertTrue(cartSteps.badgeNoVisible());
    }


    @Cuando("abre el carrito sin agregar productos")
    public void abrirCarritoVacio() {
        cartSteps.abrirCarrito();
    }

    @Cuando("intenta hacer checkout sin productos")
    public void checkoutSinProductos() {
        cartSteps.abrirCarrito();
        cartSteps.checkout();
    }

    @Entonces("debe avanzar al checkout aun sin productos")
    public void validarAvanzaCheckoutSinProductos() {
        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-one.html")
        );
    }

    @Dado("el usuario no inició sesión")
    public void noLogin() {
        // No login intencional
    }

    @Cuando("intenta acceder directamente al carrito")
    public void accesoDirectoCarrito() {
        cartSteps.accesoDirecto();
    }

    @Entonces("debe ser redirigido al login desde carrito")
    public void validarRedireccionLogin() {
        Assert.assertTrue(cartSteps.estoyEnLogin());
    }



}