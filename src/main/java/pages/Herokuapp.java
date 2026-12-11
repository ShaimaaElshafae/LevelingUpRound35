package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import utils.FluentWaitFactory;

public class Herokuapp {
    private final WebDriver driver;
    private final FluentWait<WebDriver> wait;
    public Herokuapp    (WebDriver driver) {
        // Constructor
        this.driver = driver;
        wait = FluentWaitFactory.forDriver(driver);
    }
    // Locate the checkboxes
    private final By checkbox1 = By.xpath("//form[@id='checkboxes']/text()[normalize-space()='checkbox 1']/preceding-sibling::input");
    private final By checkbox2 = By.xpath("//form[@id='checkboxes']/text()[normalize-space()='checkbox 2']/preceding-sibling::input");

    // Locate the table and find the country for the company "Ernst Handel"
    private final By countryCell = By.xpath("//tr[td[normalize-space()='Ernst Handel']]//td[count(//tr//th[normalize-space()='Country']/preceding-sibling::th)+1]");
    //locate the file input and upload button
    private final By fileInput = By.id("file-upload");
    private final By uploadButton = By.id("file-submit");
    private final By successMessage = By.xpath("//h3[text()='File Uploaded!']");
    // Locate the draggable and droppable elements
    private final By droppable = By.id("droppable");
    private final By draggable = By.id("draggable");

    public boolean clickCheckbox1() {
        WebElement checkbox = wait.until(ExpectedConditions.visibilityOfElementLocated(checkbox1));
        if (!checkbox.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(checkbox1)).click();
        }
        return wait.until(ExpectedConditions.elementSelectionStateToBe(checkbox1, true));
    }
    public boolean clickCheckbox2() {
        WebElement checkbox = wait.until(ExpectedConditions.visibilityOfElementLocated(checkbox2));
        if (!checkbox.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(checkbox2)).click();
        }
        return wait.until(ExpectedConditions.elementSelectionStateToBe(checkbox2, true));
    }

    public String getCountry() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(countryCell)).getText();
    }


public String uploadFile(String filePath) {
        wait.until(ExpectedConditions.presenceOfElementLocated(fileInput)).sendKeys(filePath);
        wait.until(ExpectedConditions.elementToBeClickable(uploadButton)).click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).getText();
    }

    public String performDragAndDrop() {


        Actions actions = new Actions(driver);
        actions.dragAndDrop(
                wait.until(ExpectedConditions.visibilityOfElementLocated(draggable)),
                wait.until(ExpectedConditions.visibilityOfElementLocated(droppable)))
                .perform();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(droppable, "Dropped!"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(droppable)).getText();
    }


}
