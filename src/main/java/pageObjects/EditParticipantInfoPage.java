package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.ParticipantPageUtility;
import utilities.WaitUtility;

public class EditParticipantInfoPage {

    WebDriver driver;

    @FindBy(name = "taskName")
    private WebElement participantNameTextFiled;

    @FindBy(name = "taskStatus")
    private WebElement participantEmailTextFiled;

    @FindBy(name = "gender")
    private WebElement participantGenderDropDown;

    @FindBy(name = "status")
    private WebElement participantStatusDropDown;

    @FindBy(name = "isfaculty")
    private WebElement facultyStatusDropDown;

    @FindBy(name = "collegeName")
    private WebElement collegeNameDropDown;

    @FindBy(name = "mobile")
    private WebElement mobileNumberTextField;

    @FindBy(xpath = "//button[contains(text(),'Save')]")
    private WebElement saveButton;

    @FindBy(xpath = "//div[contains(@class,'uui-alert-messages')]")
    private WebElement successMessage;

    public EditParticipantInfoPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public EditParticipantInfoPage editParticipantName(String participantName) {
        participantNameTextFiled.clear();
        participantNameTextFiled.sendKeys(participantName);
        return new EditParticipantInfoPage(driver);
    }

    public EditParticipantInfoPage editParticipantFacultyStatus(String isFaculty) {
        ParticipantPageUtility.selectDropDown(facultyStatusDropDown, isFaculty);
        return new EditParticipantInfoPage(driver);
    }

    public EditParticipantInfoPage editParticipantMobileNumber(String mobileNumber) {
        mobileNumberTextField.clear();
        mobileNumberTextField.sendKeys(mobileNumber);
        return new EditParticipantInfoPage(driver);
    }

    public ParticipantsPage clickOnSaveButton() throws InterruptedException {
        WaitUtility.waitForElement(driver, saveButton).click();
        Thread.sleep(2000);
        return new ParticipantsPage(driver);
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }
}
