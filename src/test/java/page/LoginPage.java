package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

@DefaultUrl("https://www.saucedemo.com/")
public class LoginPage extends PageObject {

    @FindBy(id = "user-name")
    WebElementFacade inputUsername;

    @FindBy(id = "password")
    WebElementFacade inputPassword;

    @FindBy(id = "login-button")
    WebElementFacade btnLogin;

    @FindBy(className = "title")
    WebElementFacade titleProducts;

    @FindBy(css = "h3[data-test='error']")
    WebElementFacade errorMessage;

    @FindBy(id = "react-burger-menu-btn")
    WebElementFacade menuButton;

    @FindBy(id = "logout_sidebar_link")
    WebElementFacade logoutButton;

    public void ingresarUsuario(String usuario) {
        inputUsername.type(usuario);
    }

    public void ingresarPassword(String password) {
        inputPassword.type(password);
    }

    public void clickLogin() {
        btnLogin.click();
    }

    public String obtenerTituloProductos() {
        return titleProducts.getText();
    }

    public String obtenerMensajeError() {
        return errorMessage.getText();
    }

    public void refrescarPagina() {
        getDriver().navigate().refresh();
    }

    public void abrirMenu() {
        menuButton.click();
    }

    public void clickLogout() {
        logoutButton.click();
    }
}