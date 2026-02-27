package steps;

import net.serenitybdd.annotations.Step;
import page.CheckoutInformationPage;

import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;

public class CheckoutInformationSteps {

    CheckoutInformationPage checkoutPage;


    @Step("Agregar producto al carrito")
    public void agregarProductoAlCarrito() {
        checkoutPage.agregarProducto();
        checkoutPage.irAlCarrito();
    }

    @Step("Acceder al checkout")
    public void accederAlCheckout() {
        checkoutPage.irAlCheckout();
    }


    @Step("Completar formulario con datos válidos")
    public void completarFormularioValido() {
        checkoutPage.ingresarFirstName("Juan");
        checkoutPage.ingresarLastName("Perez");
        checkoutPage.ingresarPostalCode("15001");
        checkoutPage.clickContinue();
    }

    public boolean estoyEnResumen() {
        return checkoutPage.obtenerTituloPagina().equals("Checkout: Overview");
    }

    public void cancelarCheckout() {
        checkoutPage.clickCancel();
    }

    public boolean estoyEnCarrito() {
        return getDriver().getCurrentUrl().contains("cart");
    }

    public boolean validarFormatoCampos() {
        return checkoutPage.obtenerValorFirstName().matches("[A-Za-z]+")
                && checkoutPage.obtenerValorLastName().matches("[A-Za-z]+")
                && checkoutPage.obtenerValorPostalCode().matches("[0-9]+");
    }

    public void continuarSinNombre() {
        checkoutPage.ingresarLastName("Perez");
        checkoutPage.ingresarPostalCode("15001");
        checkoutPage.clickContinue();
    }

    public void continuarSinApellido() {
        checkoutPage.ingresarFirstName("Juan");
        checkoutPage.ingresarPostalCode("15001");
        checkoutPage.clickContinue();
    }

    public void continuarSinPostal() {
        checkoutPage.ingresarFirstName("Juan");
        checkoutPage.ingresarLastName("Perez");
        checkoutPage.clickContinue();
    }

    public void continuarTodoVacio() {
        checkoutPage.clickContinue();
    }

    public boolean contieneMensajeError(String texto) {
        return checkoutPage.obtenerMensajeError().contains(texto);
    }

    public void ingresarDatosSinContinuar() {
        checkoutPage.ingresarFirstName("Juan");
        checkoutPage.ingresarLastName("Perez");
        checkoutPage.ingresarPostalCode("15001");
    }

    public void regresarDesdeResumen() {
        getDriver().navigate().back();
    }

    public boolean estoyEnInformacion() {
        return checkoutPage.obtenerTituloPagina()
                .equals("Checkout: Your Information");
    }
}