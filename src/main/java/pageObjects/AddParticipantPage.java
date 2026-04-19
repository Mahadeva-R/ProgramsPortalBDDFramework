package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.ParticipantPageUtility;
import utilities.WaitUtility;

public class AddParticipantPage {

    WebDriver driver;

    @FindBy(name = "taskName")
    private WebElement participantNameTextField;

    @FindBy(name = "taskStatus")
    private WebElement participantEmailTextField;

    @FindBy(name = "gender")
    private WebElement participantGenderDropDown;

    @FindBy(name = "status")
    private WebElement participantStatusDropDown;

    @FindBy(name = "isfaculty")
    private WebElement facultyStatusDropDown;

    @FindBy(name = "collegeName")
    private WebElement collegeNameDropDown;

    @FindBy(name = "mobile")
    private WebElement mobileNumberTextFiled;

    @FindBy(xpath = "//button[contains(text(),'Save')]")
    private WebElement saveButton;

    @FindBy(xpath = "//div[contains(@class,'uui-alert-messages')]")
    private WebElement successMessage;

    public AddParticipantPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public AddParticipantPage addParticipantName(String participantName) throws InterruptedException {
        Thread.sleep(2000);
        WaitUtility.waitForElement(driver, participantNameTextField).sendKeys(participantName);
        return new AddParticipantPage(driver);
    }

    public AddParticipantPage addParticipantEmail(String participantEmail) {
        participantEmailTextField.sendKeys(participantEmail);
        return new AddParticipantPage(driver);
    }

    public AddParticipantPage addParticipantGender(String gender) {
        ParticipantPageUtility.selectDropDown(participantGenderDropDown, gender);
        return new AddParticipantPage(driver);
    }

    public AddParticipantPage addParticipantStatus(String status) {
        ParticipantPageUtility.selectDropDown(participantStatusDropDown, status);
        return new AddParticipantPage(driver);
    }

    public AddParticipantPage addParticipantFacultyStatus(String isFaculty) {
        ParticipantPageUtility.selectDropDown(facultyStatusDropDown, isFaculty);
        return new AddParticipantPage(driver);
    }

    public AddParticipantPage addParticipantCollegeName(String collegeName) {
        new Select(collegeNameDropDown).selectByIndex(5);
        return new AddParticipantPage(driver);
    }

    public AddParticipantPage addParticipantMobileNumber(String mobileNumber) {
        WaitUtility.waitForElement(driver, mobileNumberTextFiled).sendKeys(mobileNumber);
        return new AddParticipantPage(driver);
    }

    public ParticipantsPage clickOnSaveButton() throws InterruptedException {
        WaitUtility.waitForElement(driver, saveButton).click();
        return new ParticipantsPage(driver);
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }

}
