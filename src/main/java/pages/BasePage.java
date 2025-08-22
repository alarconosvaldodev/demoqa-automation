package pages;

import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

@Getter
public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[contains(@class,'header-wrapper')][.//div[text()='Book Store Application']]")
    WebElement bookStoreAppCard;

    @FindBy(xpath = "//span[text()='Book Store']")
    WebElement opcionBookStore;

    @FindBy(xpath = "//span[text()='Profile']")
    WebElement opcionProfile;

    @FindBy(xpath = "//div[text()='Alerts, Frame & Windows']")
    WebElement alertsFrameAndWindows;

    @FindBy(xpath = "//span[text()='Nested Frames']")
    WebElement nestedFrames;

    @FindBy(xpath = "//div[text()='Forms']")
    WebElement forms;

    @FindBy(xpath = "//span[text()='Practice Form']")
    WebElement practiceForm;

    public void irABookStoreApplication() {
        sideMenu(bookStoreAppCard);
    }

    public void irABookStore() {
        sideMenu(opcionBookStore);
    }

    public void irAProfile() {
        sideMenu(opcionProfile);
    }

    public void irAAlertsFrameAndWindows() {
        sideMenu(alertsFrameAndWindows);
    }

    public void irANestedFrames() {
        sideMenu(nestedFrames);
    }

    public void irAForms() {
        sideMenu(forms);
    }

    public void irAPracticeforms() {
        sideMenu(practiceForm);
    }

    public void retroceder() {
        driver.navigate().back();
    }

    public void setElement(String element) {
        driver.findElement(By.xpath("//div[text()='"+element+"']")).click();
    }

    public WebElement findElementFromText(String text) {
        return driver.findElement(By.xpath("//*[contains((text()), '" + text + "')]"));
    }

    public void sideMenu(WebElement element) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
}
