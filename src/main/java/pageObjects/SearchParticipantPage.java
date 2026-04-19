package pageObjects;

import java.util.LinkedList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import exceptions.NoSuchParticipantException;
import utilities.ParticipantPageUtility;
import utilities.WaitUtility;


public class SearchParticipantPage {

    private WebDriver driver;

    @FindBy(xpath = "//input[@type='search']")
    private WebElement searchTextField;

    @FindBy(xpath = "//td[@class='dataTables_empty']")
    private WebElement emptyTable;

    @FindBy(xpath = "//tr[@class='odd']/td[2]")
    private WebElement matchingParticipant;

    @FindBy(xpath = "//button[@data-original-title='Edit Participant']")
    private WebElement editParticipantIcon;

    @FindBy(xpath = "//button[@class='uui-button raspberry']")
    private WebElement deleteParticipantIcon;

    @FindBy(xpath = "(//tr[@class='odd']/td)[position()>=1 and position()<=6]")
    private List<WebElement> participantInfo;

    public SearchParticipantPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public EditParticipantInfoPage navigateToEditParticipantPage(String participantEmail) throws Exception {
        WaitUtility.waitForElement(driver, searchTextField).sendKeys(participantEmail);
        ParticipantPageUtility.searchParticipantByEmail(matchingParticipant, editParticipantIcon);
        return new EditParticipantInfoPage(driver);
    }

    public DeleteParticipantInfoPage navigateToDeleteParticipantInfoPage(String participantEmail) throws Exception {
        WaitUtility.fluentWaitForElement(driver, searchTextField).sendKeys(participantEmail);
        Thread.sleep(1000);
        ParticipantPageUtility.searchParticipantByEmail(matchingParticipant, deleteParticipantIcon);
        return new DeleteParticipantInfoPage(driver);
    }

    public List<String> getParticipantInfoFromUI() {
        List<String> participantData = new LinkedList<>();
        for (WebElement participant : participantInfo) {
            participantData.add(WaitUtility.waitForElement(driver, participant).getText());
        }
        return participantData;
    }

    public void searchParticipant(String expectedParticipantEmail) throws Exception {
        WaitUtility.waitForElement(driver, searchTextField).sendKeys(expectedParticipantEmail);
    }

    public String getParticipantEmail(String expectedParticipantEmail) throws NoSuchParticipantException, InterruptedException {
        String participantEmail;
        Thread.sleep(1500);
        WaitUtility.fluentWaitForElement(driver, searchTextField).sendKeys(expectedParticipantEmail);
        if (WaitUtility.fluentWaitForElement(driver, matchingParticipant).getText().equals(expectedParticipantEmail)) {
            participantEmail = matchingParticipant.getText();
        } else {
            throw new NoSuchParticipantException("No Matching records found : ");
        }
        return participantEmail;
    }

    public String getEmptyTableMessage(String expectedParticipantEmail) {
        WaitUtility.waitForElement(driver, searchTextField).sendKeys(expectedParticipantEmail);
        return WaitUtility.waitForElement(driver, emptyTable).getText();
    }

}
