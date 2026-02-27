package steps;

import net.serenitybdd.annotations.Step;
import page.CartPage;

public class CartSteps {

    CartPage cartPage;

    @Step
    public void agregarUnProducto() {
        cartPage.agregarPrimerProducto();
    }

    @Step
    public void agregarDosProductos() {
        cartPage.agregarDosProductos();
    }

    @Step
    public void removerProducto() {
        cartPage.removerPrimerProducto();
    }

    @Step
    public void abrirCarrito() {
        cartPage.abrirCarrito();
    }



    public boolean validarCantidad(int cantidad) {
        return cartPage.cantidadProductosCarrito() == cantidad;
    }

    public boolean validarBadge(String esperado) {
        return cartPage.obtenerBadge().equals(esperado);
    }

    public boolean badgeNoVisible() {
        return !cartPage.badgeVisible();
    }

    public void checkout() {
        cartPage.hacerCheckout();
    }

    public boolean estoyEnCarrito() {
        return cartPage.estoyEnCarrito();
    }

    public boolean estoyEnLogin() {
        return cartPage.estoyEnLogin();
    }

    public void accesoDirecto() {
        cartPage.accesoDirectoCarrito();
    }
}
