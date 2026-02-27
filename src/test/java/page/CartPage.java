package page;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends PageObject {

    @FindBy(className = "shopping_cart_link")
    private WebElementFacade carritoIcono;

    @FindBy(className = "shopping_cart_badge")
    private WebElementFacade carritoBadge;

    @FindBy(className = "cart_item")
    private List<WebElementFacade> productosCarrito;

    @FindBy(id = "checkout")
    private WebElementFacade botonCheckout;

    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    private List<WebElementFacade> botonesAgregar;

    @FindBy(xpath = "//button[contains(text(),'Remove')]")
    private List<WebElementFacade> botonesRemover;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElementFacade btnAddBackpack;

    @FindBy(className = "shopping_cart_link")
    WebElementFacade iconCart;

    @FindBy(id = "checkout")
    WebElementFacade btnCheckout;



    public void agregarPrimerProducto() {
        botonesAgregar.get(0).click();
    }

    public void agregarDosProductos() {
        botonesAgregar.get(0).click();
        botonesAgregar.get(1).click();
    }

    public void removerPrimerProducto() {
        if (!botonesRemover.isEmpty()) {
            botonesRemover.get(0).click();
        }
    }

    public void abrirCarrito() {
        carritoIcono.click();
    }

    public int cantidadProductosCarrito() {
        return productosCarrito.size();
    }

    public String obtenerBadge() {
        return carritoBadge.isPresent() ? carritoBadge.getText() : "0";
    }

    public boolean badgeVisible() {
        return carritoBadge.isPresent();
    }

    public void hacerCheckout() {
        botonCheckout.click();
    }

    public boolean estoyEnCarrito() {
        return getDriver().getCurrentUrl().contains("cart.html");
    }

    public boolean estoyEnLogin() {
        return getDriver().getCurrentUrl().contains("saucedemo.com");
    }

    public void accesoDirectoCarrito() {
        getDriver().get("https://www.saucedemo.com/cart.html");
    }



}