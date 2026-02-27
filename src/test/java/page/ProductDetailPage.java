package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class ProductDetailPage extends PageObject {

    @FindBy(className = "inventory_details_name")
    private WebElementFacade nombreProducto;

    @FindBy(className = "inventory_details_price")
    private WebElementFacade precioProducto;

    @FindBy(id = "add-to-cart")
    private WebElementFacade botonAgregar;

    @FindBy(id = "remove")
    private WebElementFacade botonRemover;

    @FindBy(id = "back-to-products")
    private WebElementFacade botonBack;

    public String obtenerNombreProducto() {
        return nombreProducto.getText();
    }

    public String obtenerPrecioProducto() {
        return precioProducto.getText();
    }

    public void agregarProducto() {
        botonAgregar.click();
    }

    public void removerProducto() {
        if (botonRemover.isPresent()) {
            botonRemover.click();
        }
    }

    public void volverInventario() {
        botonBack.click();
    }
}