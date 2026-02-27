package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CheckoutInformationPage extends PageObject {

    @FindBy(id = "first-name")
    WebElementFacade inputFirstName;

    @FindBy(id = "last-name")
    WebElementFacade inputLastName;

    @FindBy(id = "postal-code")
    WebElementFacade inputPostalCode;

    @FindBy(id = "continue")
    WebElementFacade btnContinue;

    @FindBy(id = "cancel")
    WebElementFacade btnCancel;

    @FindBy(css = "h3[data-test='error']")
    WebElementFacade errorMessage;

    @FindBy(className = "title")
    WebElementFacade pageTitle;

    @FindBy(id = "checkout")
    private WebElementFacade botonCheckout;

    @FindBy(className = "shopping_cart_link")
    WebElementFacade iconCart;

    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    private List<WebElementFacade> botonesAgregar;


    public void agregarProducto() {
        botonesAgregar.get(0).click();
    }

    public void irAlCarrito() {
        iconCart.click();
    }

    public void irAlCheckout() {
        botonCheckout.click();
    }
    public void ingresarFirstName(String nombre) {
        inputFirstName.type(nombre);
    }

    public void ingresarLastName(String apellido) {
        inputLastName.type(apellido);
    }

    public void ingresarPostalCode(String postal) {
        inputPostalCode.type(postal);
    }

    public void clickContinue() {
        btnContinue.click();
    }

    public void clickCancel() {
        btnCancel.click();
    }

    public String obtenerTituloPagina() {
        return pageTitle.getText();
    }

    public String obtenerMensajeError() {
        return errorMessage.getText();
    }

    public String obtenerValorFirstName() {
        return inputFirstName.getValue();
    }

    public String obtenerValorLastName() {
        return inputLastName.getValue();
    }

    public String obtenerValorPostalCode() {
        return inputPostalCode.getValue();
    }
}