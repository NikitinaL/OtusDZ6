package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SubmittedFormPage extends BasePage {

    private static final By HEADING = By.xpath("//h3[text()='Form Submitted']");
    private static final By SUBMITTED_TABLE = By.id("submitted-data");

    public SubmittedFormPage(WebDriver driver) {
        super(driver);
    }

    public String getSubmittedValue(String fieldName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(HEADING));
        return driver.findElement(By.xpath(
                "//table[@id='submitted-data']//td[text()='" + fieldName + "']/following-sibling::td"
        )).getText();
    }

    public void assertSubmittedValue(String fieldName, String expectedValue) {
        String actualValue = getSubmittedValue(fieldName);
        Assertions.assertEquals(expectedValue, actualValue,
                "Поле '" + fieldName + "' должно содержать значение: " + expectedValue);
    }
}
