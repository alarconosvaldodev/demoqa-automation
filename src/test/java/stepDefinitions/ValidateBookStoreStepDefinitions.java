package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import steps.ValidateBookStoreSteps;

public class ValidateBookStoreStepDefinitions {

    ValidateBookStoreSteps validateBookStoreSteps = new ValidateBookStoreSteps();

    @Given("que abro la página de login")
    public void abrirLoginPage() {
        validateBookStoreSteps.abrirLogin();
    }

    @When("inicio sesión con {string} {string}")
    public void iniciarSesion(String user, String pass) {
        validateBookStoreSteps.login(user, pass);
    }

    @When("agrego el libro {string} a mi colección")
    public void agregarLibro(String bookName) {
        validateBookStoreSteps.agregarLibro(bookName);
    }

    @When("verifico en mi perfil que el libro {string} está en la colección")
    public void verificarLibro(String libro) {
        Assert.assertTrue(validateBookStoreSteps.verificarLibroEnPerfil(libro));
    }

    @When("elimino el libro {string}")
    public void eliminarLibro(String libro) {
        validateBookStoreSteps.eliminarLibro(libro);
    }

    @When("elimino la cuenta en el módulo Profile")
    public void eliminarCuenta() {
        validateBookStoreSteps.eliminarCuenta();
    }

    @Then("valido que no me permita iniciar sesión con {string} {string}")
    public void validarLoginInvalido(String user, String pass) {
        //Assert.assertTrue(validateBookStoreSteps.loginInvalido(user, pass));
    }
}
