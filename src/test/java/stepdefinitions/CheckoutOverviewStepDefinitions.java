package stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;
import steps.CheckoutOverviewSteps;

public class CheckoutOverviewStepDefinitions {
    @Steps
    CheckoutOverviewSteps overviewSteps;

    @Y ("completó información del checkout")
    public void completoInformacionDelCheckout() {

        overviewSteps.accederAlCheckout();
        overviewSteps.completarFormularioValido();
    }

    @Entonces("debe visualizar productos en el resumen")
    public void validarProductos() {
        Assert.assertTrue(overviewSteps.validarProductosEnResumen());
    }

    @Entonces("el subtotal debe ser correcto")
    public void validarSubtotal() {
        Assert.assertTrue(overviewSteps.validarSubtotalCorrecto());
    }

    @Entonces("el impuesto debe ser correcto")
    public void validarTax() {
        Assert.assertTrue(overviewSteps.validarImpuestoCorrecto());
    }

    @Entonces("el total final debe ser correcto")
    public void validarTotal() {
        Assert.assertTrue(overviewSteps.validarTotalCorrecto());
    }

    @Cuando("cancela la compra")
    public void cancelarCompra() {
        overviewSteps.cancelarCompra();
    }

    @Entonces("debe volver al inventario")
    public void regresarInventario() {
        Assert.assertTrue(overviewSteps.estoyEnInventory());
    }

    @Cuando("refresca la página de resumen")
    public void refrescarResumen() {
        overviewSteps.refrescarPagina();
    }

    @Entonces("no debe permitir continuar sin productos")
    public void validarSinProductos() {
        Assert.assertTrue(overviewSteps.noPermiteContinuarSinProductos());
    }

    @Entonces("debe redirigir al login si no hay sesión")
    public void validarRedireccionLogin() {
        Assert.assertTrue(overviewSteps.accesoSinSesionRedirigeLogin());
    }
}
