package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFramesPage extends BasePage {

    public NestedFramesPage(WebDriver driver) {
        super(driver);
    }

    public String getParentText() {
        driver.switchTo().frame("frame1");
        String text = driver.findElement(By.tagName("body")).getText();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getChildText() {
        driver.switchTo().frame("frame1");
        driver.switchTo().frame(0);
        String text = driver.findElement(By.tagName("p")).getText();
        driver.switchTo().defaultContent();
        return text;
    }
}
