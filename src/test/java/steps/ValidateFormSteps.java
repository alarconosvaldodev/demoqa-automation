package steps;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import pages.*;
import stepDefinitions.Hooks;
import utils.Utils;

public class ValidateFormSteps {

    private WebDriver driver = Hooks.driver;
    NestedFramesPage nestedFramesPage;
    PracticeFormPage practiceFormPage;

    public ValidateFormSteps() {
    }

    public void abrirNestedFrames() {
        //driver.get("https://demoqa.com/nestedframes");
        nestedFramesPage = new NestedFramesPage(driver);
        nestedFramesPage.irAAlertsFrameAndWindows();
        nestedFramesPage.irANestedFrames();
    }

    public String getParentFrameText() {
        return nestedFramesPage.getParentText();
    }

    public String getChildFrameText() {
        return nestedFramesPage.getChildText();
    }

    public void llenarPracticeForm() {
        practiceFormPage = new PracticeFormPage(driver);
        practiceFormPage.irAForms();
        practiceFormPage.irAPracticeforms();
        Utils.scrollDown(500);
        practiceFormPage.getFirstNameInput().sendKeys("Prueba01");
        practiceFormPage.getLastNameInput().sendKeys("Prueba01");
        practiceFormPage.getEmailInput().sendKeys("prueba@yopmail.com");
        practiceFormPage.getGenderFemale().click();
        practiceFormPage.getMobileInput().sendKeys("3004441234");
        practiceFormPage.seleccionarFechaNacimiento("September", "2000", "27");
        Utils.wait(1);
        practiceFormPage.getSubjectsInput().sendKeys("Aspirante");
        Utils.scrollDown(500);
        practiceFormPage.getHobbyMusic().click();
        //practiceFormPage.subirImagen();
        practiceFormPage.getCurrentAddressInput().sendKeys("Autopista Norte al oriente");
        practiceFormPage.getStateInput().click();
        Utils.wait(1);
        practiceFormPage.setElement("Haryana");
        Utils.wait(1);
        practiceFormPage.getCityInput().click();
        Utils.wait(1);
        practiceFormPage.setElement("Karnal");
        Utils.wait(1);
        practiceFormPage.getSubmitBtn().click();
        Utils.wait(1);
        Utils.setZoom(0.8);
        Utils.wait(2);
        practiceFormPage.findElementFromText("Close").click();
    }
}
