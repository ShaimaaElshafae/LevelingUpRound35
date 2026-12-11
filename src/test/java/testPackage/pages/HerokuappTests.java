package testPackage.pages;

import pages.Herokuapp;
import testPackage.pages.template.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.ExcelReader;
import java.nio.file.Path;

public class HerokuappTests extends BaseTest {
    Herokuapp herokuapp;
    String excelPath = "src/test/resources/TestDataExcel.xlsx";
    String sheetName = "Sheet1";
    @BeforeMethod
    public void setupHerokuapp() {
        herokuapp=new Herokuapp(getDriver());
    }
/*#6
________________ Basic ________________
Open Google Chrome
Navigate to [http://the-internet.herokuapp.com/checkboxes]
Check Checkbox 1
Assert that both Checkboxes are checked
Close Google Chrome
*/

    @Test
    public void testHerokuappCheckboxes() {
        getDriver().get("http://the-internet.herokuapp.com/checkboxes");

        // Assert that both checkboxes are checked
        Assert.assertTrue(herokuapp.clickCheckbox1() && herokuapp.clickCheckbox2()
                , "Checkbox 1 or Checkbox 2 or both are not checked.");

    }

    /* #7
________________ Moderate ________________
Open Google Chrome
Navigate to [https://www.w3schools.com/html/html_tables.asp]
Assert that the Country for the Company [Ernst Handel] is [Austria]
Close Google Chrome
*/
    @Test
    public void testW3SchoolsHtmlTable() {
        String expectedCountry = ExcelReader.getCellData(excelPath, sheetName, 5, 2);
        //navigate to the W3Schools HTML Tables page
        getDriver().get("https://www.w3schools.com/html/html_tables.asp");
        // Assert that the country is Austria
        Assert.assertEquals(herokuapp.getCountry(), expectedCountry, "The country for Ernst Handel is not Austria.");
    }

    /*#8
________________ Moderate ________________
Open Google Chrome
Navigate to [http://the-internet.herokuapp.com/upload]
Upload a small image file
Assert that the file was uploaded successfully
Close Google Chrome
*/
    @Test
    public void testHerokuappUpload() {
        String expectedUploadMessage = ExcelReader.getCellData(excelPath, sheetName, 7, 2);
        //navigate to the Herokuapp Upload page
        getDriver().get("http://the-internet.herokuapp.com/upload");

        Assert.assertEquals
                (herokuapp.uploadFile(Path.of("src/test/resources/AITOOLS.png").toAbsolutePath().normalize().toString()),
                        expectedUploadMessage, "File upload was not successful.");

    }

    /*#9
________________ Moderate ________________
Open Google Chrome
Navigate to [https://jqueryui.com/resources/demos/droppable/default.html]
Drag [Drag me to my target] and drop it on [Drop here]
Assert that the text has been changed to [Dropped!]
Close Google Chrome
*/
@Test
public void testJQueryUIDragAndDrop() {

        getDriver().get("https://jqueryui.com/resources/demos/droppable/default.html");
    // Assert that the text has been changed to "Dropped!"
        Assert.assertEquals(herokuapp.performDragAndDrop(), "Dropped!", "The text did not change to 'Dropped!'");
    }
}
