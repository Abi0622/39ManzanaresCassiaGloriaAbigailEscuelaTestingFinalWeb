package stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;
import steps.CheckoutInformationSteps;

public class CheckoutInformationStepDefinitions {

    @Steps
    CheckoutInformationSteps checkoutSteps;


    @Cuando("agrega un producto al carrito")
    public void agrega_un_producto_al_carrito() {
        checkoutSteps.agregarProductoAlCarrito();
    }

    @Cuando("accede al checkout")
    public void accede_al_checkout() {
        checkoutSteps.accederAlCheckout();
    }

    @Cuando("completa los datos válidos del checkout")
    public void completarDatosValidos() {
        checkoutSteps.completarFormularioValido();
    }

    @Entonces("debe navegar al resumen de compra")
    public void validarResumen() {
        Assert.assertTrue(checkoutSteps.estoyEnResumen());
    }

    @Cuando("cancela el checkout")
    public void cancelar() {
        checkoutSteps.cancelarCheckout();
    }

    @Entonces("debe regresar al carrito")
    public void validarRegresoCarrito() {
        Assert.assertTrue(checkoutSteps.estoyEnCarrito());
    }

    @Entonces("los campos deben mantener formato correcto")
    public void validarFormato() {
        Assert.assertTrue(checkoutSteps.validarFormatoCampos());
    }

    @Cuando("intenta continuar sin nombre")
    public void sinNombre() {
        checkoutSteps.continuarSinNombre();
    }

    @Cuando("intenta continuar sin apellido")
    public void sinApellido() {
        checkoutSteps.continuarSinApellido();
    }

    @Cuando("intenta continuar sin postal code")
    public void sinPostal() {
        checkoutSteps.continuarSinPostal();
    }

    @Cuando("intenta continuar con todos los campos vacíos")
    public void todosVacios() {
        checkoutSteps.continuarTodoVacio();
    }

    @Entonces("debe visualizar mensaje de error {string}")
    public void validarError(String mensaje) {
        Assert.assertTrue(checkoutSteps.contieneMensajeError(mensaje));
    }

    @Cuando("ingresa datos válidos sin continuar")
    public void ingresarSinContinuar() {
        checkoutSteps.ingresarDatosSinContinuar();
    }

    @Cuando("regresa desde el resumen")
    public void regresarResumen() {
        checkoutSteps.regresarDesdeResumen();
    }

    @Entonces("debe volver a la pantalla de información")
    public void validarPantallaInfo() {
        Assert.assertTrue(checkoutSteps.estoyEnInformacion());
    }

}