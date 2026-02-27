package steps;

import net.serenitybdd.annotations.Step;
import page.InventoryPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventorySteps {

    InventoryPage inventoryPage;

    @Step("Validar cantidad de productos")
    public boolean validarCantidadProductos(int cantidadEsperada) {
        return inventoryPage.obtenerCantidadProductos() == cantidadEsperada;
    }

    @Step("Ordenar productos A-Z")
    public void ordenarAZ() {
        inventoryPage.seleccionarFiltro("az");
    }

    @Step("Ordenar productos Z-A")
    public void ordenarZA() {
        inventoryPage.seleccionarFiltro("za");
    }

    @Step("Ordenar productos por precio menor a mayor")
    public void ordenarPrecioAsc() {
        inventoryPage.seleccionarFiltro("lohi");
    }

    public boolean validarOrdenAscendente() {
        List<String> actual = inventoryPage.obtenerNombresProductos();
        List<String> esperado = new ArrayList<>(actual);
        Collections.sort(esperado);
        return actual.equals(esperado);
    }

    public boolean validarOrdenDescendente() {
        List<String> actual = inventoryPage.obtenerNombresProductos();
        List<String> esperado = new ArrayList<>(actual);
        esperado.sort(Collections.reverseOrder());
        return actual.equals(esperado);
    }

    public boolean validarPrecioAscendente() {
        List<Double> actual = inventoryPage.obtenerPreciosProductos();
        List<Double> esperado = new ArrayList<>(actual);
        Collections.sort(esperado);
        return actual.equals(esperado);
    }

    public boolean noExisteError() {
        return !inventoryPage.existeMensajeError();
    }
}