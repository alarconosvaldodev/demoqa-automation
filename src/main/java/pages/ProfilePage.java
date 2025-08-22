package pages;

import lombok.Getter;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

@Getter
public class ProfilePage extends BasePage {

    @FindBy(id = "delete-record-undefined")
    WebElement deleteBookBtn;

    @FindBy(id = "closeSmallModal-ok")
    WebElement confirmDeleteBtn;

    @FindBy(id = "submit")
    WebElement deleteAccountBtn;

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public boolean verificarLibro(String titulo) {
        try {
            return driver.findElement(By.linkText(titulo)).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void eliminarLibro(String titulo) {
        driver.findElement(By.linkText(titulo)).click();
        deleteBookBtn.click();
        confirmDeleteBtn.click();
        driver.switchTo().alert().accept();
    }

}
