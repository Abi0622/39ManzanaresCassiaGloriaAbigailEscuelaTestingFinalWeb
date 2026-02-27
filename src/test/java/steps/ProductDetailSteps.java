package steps;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.annotations.findby.By;
import page.ProductDetailPage;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;

public class ProductDetailSteps {

    ProductDetailPage detailPage;

    @Step("Abrir primer producto")
    public void abrirPrimerProducto() {
        ThucydidesWebDriverSupport.getDriver()
                .findElement(By.className("inventory_item_name"))
                .click();
    }

    public boolean validarNombre(String esperado) {
        return detailPage.obtenerNombreProducto().equals(esperado);
    }

    public boolean validarPrecio(String esperado) {
        return detailPage.obtenerPrecioProducto().equals(esperado);
    }

    public void agregarProducto() {
        detailPage.agregarProducto();
    }

    public void removerProducto() {
        detailPage.removerProducto();
    }

    public void volverAProductos() {
        detailPage.volverInventario();
    }

    public void accederDirectoDetalle() {
        ThucydidesWebDriverSupport.getDriver()
                .get("https://www.saucedemo.com/inventory-item.html?id=4");
    }

    public void refrescarPagina() {
        ThucydidesWebDriverSupport.getDriver().navigate().refresh();
    }

    public boolean estoyEnLogin() {
        return ThucydidesWebDriverSupport.getDriver()
                .getCurrentUrl()
                .contains("saucedemo.com");
    }

    public boolean estoyEnInventario() {
        return ThucydidesWebDriverSupport.getDriver()
                .getCurrentUrl()
                .contains("inventory.html");
    }

}