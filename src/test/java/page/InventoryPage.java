package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends PageObject {

    @FindBy(className = "inventory_item")
    private List<WebElementFacade> listaProductos;

    @FindBy(className = "inventory_item_name")
    private List<WebElementFacade> nombresProductos;

    @FindBy(className = "inventory_item_price")
    private List<WebElementFacade> preciosProductos;

    @FindBy(className = "product_sort_container")
    private WebElementFacade filtroOrden;

    @FindBy(css = "h3[data-test='error']")
    private WebElementFacade mensajeError;

    public int obtenerCantidadProductos() {
        return listaProductos.size();
    }

    public void seleccionarFiltro(String valor) {
        filtroOrden.selectByValue(valor);
    }

    public List<String> obtenerNombresProductos() {
        return nombresProductos.stream()
                .map(WebElementFacade::getText)
                .collect(Collectors.toList());
    }

    public List<Double> obtenerPreciosProductos() {
        return preciosProductos.stream()
                .map(WebElementFacade::getText)
                .map(texto -> texto.replace("$", ""))
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    public boolean existeMensajeError() {
        return mensajeError.isPresent();
    }
}