package steps;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.model.environment.ConfiguredEnvironment;
import page.LoginPage;

import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;


public class LoginSteps {

    LoginPage loginPage;


    private String getProperty(String key) {
        return ConfiguredEnvironment
                .getEnvironmentVariables()
                .getProperty(key);
    }


    @Step("Abrir página login")
    public void abrirPaginaLogin() {
        loginPage.open();
    }

    public void loginValido() {
        loginPage.ingresarUsuario(getProperty("credentials.user_valido"));
        loginPage.ingresarPassword(getProperty("credentials.password_valido"));
        loginPage.clickLogin();
    }

    public void loginUsuarioBloqueado() {
        loginPage.ingresarUsuario(getProperty("credentials.user_bloqueado"));
        loginPage.ingresarPassword(getProperty("credentials.password_valido"));
        loginPage.clickLogin();
    }

    public void loginPasswordIncorrecto() {
        loginPage.ingresarUsuario(getProperty("credentials.user_valido"));
        loginPage.ingresarPassword(getProperty("credentials.password_invalido"));
        loginPage.clickLogin();
    }

    public void loginSinUsuario() {
        loginPage.ingresarPassword(getProperty("credentials.password_valido"));
        loginPage.clickLogin();
    }

    public void loginSinPassword() {
        loginPage.ingresarUsuario(getProperty("credentials.user_valido"));
        loginPage.clickLogin();
    }

    public boolean estoyEnProductos() {
        return loginPage.obtenerTituloProductos().equals("Products");
    }

    public boolean contieneMensaje(String texto) {
        return loginPage.obtenerMensajeError().contains(texto);
    }

    public void refrescar() {
        loginPage.refrescarPagina();
    }

    public void cerrarSesion() {
        loginPage.abrirMenu();
        loginPage.clickLogout();
    }
    public boolean estoyEnLogin() {
        return getDriver().getCurrentUrl().contains("saucedemo");
    }
}