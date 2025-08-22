package steps;

import org.openqa.selenium.WebDriver;
import pages.*;

import stepDefinitions.Hooks;
import utils.Utils;


public class ValidateBookStoreSteps {

    private WebDriver driver = Hooks.driver;

    LoginPage loginPage;
    BookStorePage bookStorePage;
    ProfilePage profilePage;

    public void abrirLogin() {
        driver.get("https://demoqa.com/login");
    }

    public void login(String user, String pass) {
        loginPage = new LoginPage(driver);
        loginPage.login(user, pass);
    }

    public void agregarLibro(String bookName) {
        bookStorePage = new BookStorePage(driver);
        bookStorePage.irABookStoreApplication();
        bookStorePage.irABookStore();
        Utils.wait(1);
        bookStorePage.seleccionarLibro(bookName);
        Utils.wait(2);
        bookStorePage.retroceder();
    }

    public boolean verificarLibroEnPerfil(String libro) {
        profilePage = new ProfilePage(driver);
        return profilePage.verificarLibro(libro);
    }

    public void eliminarLibro(String libro) {
        profilePage.eliminarLibro(libro);
    }

    public void eliminarCuenta() {
        profilePage = new ProfilePage(driver);
        profilePage.irABookStoreApplication();
        profilePage.irAProfile();
        Utils.wait(10);
        Utils.setZoom(0.7);
        profilePage.findElementFromText("Delete Account").click();
        Utils.wait(1);
        profilePage.findElementFromText("OK").click();
        Utils.wait(1);
        Utils.wait(2);
    }

    public boolean loginInvalido(String user, String pass) {
        abrirLogin();
        loginPage.login(user, pass);
        return loginPage.mensajeError().contains("Invalid username or password!");
    }
}
