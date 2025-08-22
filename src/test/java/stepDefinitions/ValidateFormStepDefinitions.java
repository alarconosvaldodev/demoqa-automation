package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import steps.ValidateFormSteps;

public class ValidateFormStepDefinitions {

    ValidateFormSteps validateFormSteps = new ValidateFormSteps();

    @When("navego al módulo Nested Frames")
    public void irNestedFrames() {
        validateFormSteps.abrirNestedFrames();
    }

    @Then("extraigo y muestro el texto del Parent Frame")
    public void extraerParent() {
        String text = validateFormSteps.getParentFrameText();
        System.out.println("Parent Frame: " + text);
        Assert.assertTrue(text.contains("Parent"));
    }

    @Then("extraigo y muestro el texto del Child Iframe")
    public void extraerChild() {
        String text = validateFormSteps.getChildFrameText();
        System.out.println("Child Frame: " + text);
        Assert.assertTrue(text.contains("Child"));
    }

    @When("lleno el formulario de práctica con datos válidos")
    public void llenarFormulario() {
        validateFormSteps.llenarPracticeForm();
    }
}
