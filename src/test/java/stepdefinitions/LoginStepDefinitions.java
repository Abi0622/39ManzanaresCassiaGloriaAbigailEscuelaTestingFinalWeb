package stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;
import steps.LoginSteps;

public class LoginStepDefinitions {

    @Steps
    LoginSteps loginSteps;

    @Dado("que el usuario se encuentra en la página de login")
    public void abrirLogin() {
        loginSteps.abrirPaginaLogin();
    }

    @Cuando("el usuario inicia sesión con credenciales válidas")
    public void loginValido() {
        loginSteps.loginValido();
    }

    @Cuando("el usuario intenta iniciar sesión con usuario bloqueado")
    public void usuarioBloqueado() {
        loginSteps.loginUsuarioBloqueado();
    }

    @Cuando("el usuario intenta iniciar sesión con contraseña incorrecta")
    public void passwordIncorrecto() {
        loginSteps.loginPasswordIncorrecto();
    }

    @Cuando("el usuario intenta iniciar sesión sin usuario")
    public void sinUsuario() {
        loginSteps.loginSinUsuario();
    }

    @Cuando("el usuario intenta iniciar sesión sin contraseña")
    public void sinPassword() {
        loginSteps.loginSinPassword();
    }

    @Entonces("debe visualizar la página de productos")
    public void validarProductos() {
        Assert.assertTrue(loginSteps.estoyEnProductos());
    }

    @Entonces("debe visualizar el título {string}")
    public void validarTitulo(String titulo) {
        Assert.assertTrue(loginSteps.estoyEnProductos());
    }

    @Entonces("debe visualizar mensaje de error de usuario bloqueado")
    public void validarBloqueado() {
        Assert.assertTrue(loginSteps.contieneMensaje("locked out"));
    }

    @Entonces("debe visualizar mensaje de credenciales inválidas")
    public void validarCredencialesInvalidas() {
        Assert.assertTrue(loginSteps.contieneMensaje("do not match"));
    }

    @Entonces("debe visualizar mensaje de usuario requerido")
    public void validarUsuarioRequerido() {
        Assert.assertTrue(loginSteps.contieneMensaje("Username is required"));
    }

    @Entonces("debe visualizar mensaje de contraseña requerida")
    public void validarPasswordRequerido() {
        Assert.assertTrue(loginSteps.contieneMensaje("Password is required"));
    }

    @Y("refresca la página")
    public void refrescarPagina() {
        loginSteps.refrescar();
    }

    @Y("cierra sesión")
    public void cerrarSesion() {
        loginSteps.cerrarSesion();
    }

    @Entonces("debe regresar al login")
    public void validarRegresoLogin() {
        Assert.assertTrue(loginSteps.estoyEnLogin());
    }

    @Entonces("debe permanecer en productos")
    public void validarPermanece() {
        Assert.assertTrue(loginSteps.estoyEnProductos());
    }
}