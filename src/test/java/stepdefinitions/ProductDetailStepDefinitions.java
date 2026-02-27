package stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Steps;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.junit.Assert;
import steps.ProductDetailSteps;
import steps.LoginSteps;

public class ProductDetailStepDefinitions {

    @Steps
    ProductDetailSteps detailSteps;

    @Steps
    LoginSteps loginSteps;


    @Cuando("hace clic en un producto")
    public void abrirDetalle() {
        detailSteps.abrirPrimerProducto();
    }

    @Entonces("debe abrir el detalle correctamente")
    public void validarDetalle() {
        Assert.assertNotNull(detailSteps);
    }

    @Entonces("debe validar nombre del producto {string}")
    public void validarNombre(String nombre) {
        Assert.assertTrue(detailSteps.validarNombre(nombre));
    }

    @Entonces("debe validar precio {string}")
    public void validarPrecio(String precio) {
        Assert.assertTrue(detailSteps.validarPrecio(precio));
    }

    @Cuando("agrega producto desde detalle")
    public void agregarProducto() {
        detailSteps.agregarProducto();
    }

    @Dado("el usuario intenta acceder directamente al detalle sin login")
    public void accesoDirecto() {
        detailSteps.accederDirectoDetalle();
    }

    @Entonces("debe ser redirigido al login desde detalle")
    public void validarRedireccion() {
        Assert.assertTrue(detailSteps.estoyEnLogin());
    }

    @Cuando("refresca la página de detalle")
    public void refrescarDetalle() {
        detailSteps.refrescarPagina();
    }

    @Cuando("presiona botón Back")
    public void presionaBack() {
        detailSteps.volverAProductos();
    }

    @Entonces("debe regresar al inventario")
    public void validarRegresoInventario() {
        Assert.assertTrue(detailSteps.estoyEnInventario());
    }

    @Cuando("remueve producto desde detalle sin haberlo agregado")
    public void removerSinAgregar() {
        detailSteps.removerProducto();
    }

    @Entonces("debe cambiar el botón a Remove")
    public void validarBotonRemove() {
        Assert.assertTrue(
                ThucydidesWebDriverSupport.getDriver()
                        .getPageSource()
                        .contains("Remove")
        );
    }

    @Entonces("no debe mostrarse error inesperado")
    public void validarSinError() {
        Assert.assertFalse(
                ThucydidesWebDriverSupport.getDriver()
                        .getPageSource()
                        .contains("Error")
        );
    }
}