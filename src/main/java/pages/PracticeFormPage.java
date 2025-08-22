package pages;

import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

@Getter
public class PracticeFormPage extends BasePage {

    @FindBy(id = "firstName")
    WebElement firstNameInput;

    @FindBy(id = "lastName")
    WebElement lastNameInput;

    @FindBy(id = "userEmail")
    WebElement emailInput;

    @FindBy(xpath = "//label[text()='Female']")
    WebElement genderFemale;

    @FindBy(id = "userNumber")
    WebElement mobileInput;

    @FindBy(id = "dateOfBirthInput")
    WebElement dobInput;

    @FindBy(className = "react-datepicker__month-select")
    private WebElement monthSelect;

    @FindBy(className = "react-datepicker__year-select")
    private WebElement yearSelect;

    @FindBy(xpath = "//div[contains(@class,'react-datepicker__day') and text()='27']")
    private WebElement day27;

    @FindBy(id = "subjectsInput")
    WebElement subjectsInput;

    @FindBy(xpath = "//label[text()='Music']")
    WebElement hobbyMusic;

    @FindBy(id = "uploadPicture")
    WebElement uploadPicture;

    @FindBy(id = "currentAddress")
    WebElement currentAddressInput;

    @FindBy(id = "state")
    WebElement stateInput;

    @FindBy(id = "city")
    WebElement cityInput;

    @FindBy(id = "submit")
    WebElement submitBtn;

    @FindBy(id = "closeLargeModal")
    WebElement closeBtn;

    public PracticeFormPage(WebDriver driver) {
        super(driver);
    }

    public void subirImagen() {
        String picturePath = System.getProperty("user.dir") + "/src/test/java/resources/files/imagen.png";
        uploadPicture.sendKeys(picturePath);
    }
    public void seleccionarFechaNacimiento(String mes, String año, String dia) {
        dobInput.clear();
        Select selectMes = new Select(monthSelect);
        selectMes.selectByVisibleText(mes);
        Select selectAnio = new Select(yearSelect);
        selectAnio.selectByVisibleText(año);
        WebElement diaElemento = driver.findElement(
                By.xpath("//div[contains(@class,'react-datepicker__day') and text()='" + dia + "']")
        );
        diaElemento.click();
    }
}
