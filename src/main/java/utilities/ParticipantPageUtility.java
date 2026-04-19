package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import constants.ProgramsAppConstants;
import exceptions.NoSuchParticipantException;

import java.io.File;
import java.io.IOException;

public class ParticipantPageUtility {

    public static void selectParticipantBatchByValue(WebElement selectBatchDropDown, String batchOptionValue) {
        new Select(selectBatchDropDown).selectByValue(batchOptionValue);
    }

    public static void searchParticipantByEmail(WebElement matchingParticipant, WebElement element) throws InterruptedException, NoSuchParticipantException {

        if (matchingParticipant.getText().equals(ProgramsAppConstants.PARTICIPANT_EMAIL)) {
            element.click();
            Thread.sleep(1000);
        } else {
            throw new NoSuchParticipantException(" No matching participant :");
        }
    }

    public static void selectDropDown(WebElement dropDownElement, String value) {
        new Select(dropDownElement).selectByValue(value);
    }

    public static void takeScreenshot(WebDriver driver, String screenShotFileName) throws IOException {
        File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshotFile, new File("screenshots/" + screenShotFileName + ".png"));
    }
}
