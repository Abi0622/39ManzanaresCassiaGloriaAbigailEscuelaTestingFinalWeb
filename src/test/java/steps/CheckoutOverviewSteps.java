package steps;

import net.serenitybdd.annotations.Step;
import page.CheckoutOverviewPage;

import java.util.List;

import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;

public class CheckoutOverviewSteps {

    CheckoutOverviewPage overviewPage;


    @Step("Ir al checkout desde carrito")
    public void accederAlCheckout() {
        overviewPage.clickCheckout();
    }

    @Step("Completar formulario con datos válidos")
    public void completarFormularioValido() {

        overviewPage.ingresarFirstName("Juan");
        overviewPage.ingresarLastName("Perez");
        overviewPage.ingresarPostalCode("15001");
        overviewPage.clickContinue();
    }



    public boolean validarProductosEnResumen() {
        return overviewPage.obtenerCantidadProductos() > 0;
    }

    public boolean validarSubtotalCorrecto() {
        List<Double> precios = overviewPage.obtenerPrecios();
        double suma = precios.stream().mapToDouble(Double::doubleValue).sum();
        return suma == overviewPage.obtenerSubtotalUI();
    }

    public boolean validarImpuestoCorrecto() {
        double subtotal = overviewPage.obtenerSubtotalUI();
        double taxCalculado = Math.round(subtotal * 0.08 * 100.0) / 100.0;
        return taxCalculado == overviewPage.obtenerTaxUI();
    }

    public boolean validarTotalCorrecto() {
        double subtotal = overviewPage.obtenerSubtotalUI();
        double tax = overviewPage.obtenerTaxUI();
        return (subtotal + tax) == overviewPage.obtenerTotalUI();
    }


    public void cancelarCompra() {
        overviewPage.cancelarCompra();
    }

    public boolean estoyEnInventory() {
        return getDriver().getCurrentUrl().contains("inventory");
    }

    public void refrescarPagina() {
        overviewPage.refrescar();
    }

    public boolean noPermiteContinuarSinProductos() {
        return overviewPage.obtenerCantidadProductos() == 0;
    }

    public boolean accesoSinSesionRedirigeLogin() {
        return getDriver().getCurrentUrl().contains("saucedemo");
    }
}