package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

public class BookStorePage extends BasePage {

    @FindBy(id = "addNewRecordButton")
    WebElement addToCollectionBtn;

    @FindBy(xpath = "//a[text()='Programming JavaScript Applications']")
    WebElement selectBook;

    public BookStorePage(WebDriver driver) {
        super(driver);
    }

    public void seleccionarLibro(String bookName) {
        selectBook.click();
    }

    public void addToCollection() {
        addToCollectionBtn.click();
        driver.switchTo().alert().accept();
    }

}
