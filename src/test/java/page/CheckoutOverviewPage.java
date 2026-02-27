package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

public class CheckoutOverviewPage extends PageObject {

    @FindBy(id = "first-name")
    WebElementFacade inputFirstName;

    @FindBy(id = "last-name")
    WebElementFacade inputLastName;

    @FindBy(id = "postal-code")
    WebElementFacade inputPostalCode;

    @FindBy(id = "continue")
    WebElementFacade btnContinue;

    @FindBy(id = "checkout")
    WebElementFacade btnCheckout;


    @FindBy(className = "inventory_item_name")
    List<WebElementFacade> productosResumen;

    @FindBy(className = "inventory_item_price")
    List<WebElementFacade> preciosResumen;

    @FindBy(className = "summary_subtotal_label")
    WebElementFacade labelSubtotal;

    @FindBy(className = "summary_tax_label")
    WebElementFacade labelTax;

    @FindBy(className = "summary_total_label")
    WebElementFacade labelTotal;

    @FindBy(id = "cancel")
    WebElementFacade btnCancel;

    @FindBy(id = "finish")
    WebElementFacade btnFinish;

    public void ingresarFirstName(String nombre) {
        inputFirstName.type(nombre);
    }

    public void ingresarLastName(String apellido) {
        inputLastName.type(apellido);
    }

    public void ingresarPostalCode(String codigo) {
        inputPostalCode.type(codigo);
    }

    public void clickContinue() {
        btnContinue.waitUntilClickable().click();
    }

    public void clickCheckout() {
        btnCheckout.waitUntilClickable().click();
    }

    public int obtenerCantidadProductos() {
        return productosResumen.size();
    }

    public List<Double> obtenerPrecios() {
        return preciosResumen.stream()
                .map(e -> e.getText().replace("$", ""))
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    public double obtenerSubtotalUI() {
        return extraerValor(labelSubtotal.getText());
    }

    public double obtenerTaxUI() {
        return extraerValor(labelTax.getText());
    }

    public double obtenerTotalUI() {
        return extraerValor(labelTotal.getText());
    }

    private double extraerValor(String texto) {
        return Double.parseDouble(texto.replaceAll("[^0-9.]", ""));
    }

    public void cancelarCompra() {
        btnCancel.click();
    }

    public void finalizarCompra() {
        btnFinish.click();
    }

    public void refrescar() {
        getDriver().navigate().refresh();
    }
}