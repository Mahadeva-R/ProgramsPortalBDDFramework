package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class ProgramsHomePage {

    WebDriver driver;

    @FindBy(className = "uui-toggle-box")
    private WebElement toggleMenuBar;

    @FindBy(xpath = "//app-sidebar//span[text()='Programs management']")
    private WebElement programsManagementLink;

    @FindBy(xpath = "//app-sidebar//span[.='Participants']")
    private WebElement participantsLink;

    public ProgramsHomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public ParticipantsPage navigateToParticipantPage() {
        WaitUtility.waitForElement(driver, toggleMenuBar).click();
        WaitUtility.waitForElement(driver, programsManagementLink).click();
        WaitUtility.waitForElement(driver, participantsLink).click();
        return new ParticipantsPage(driver);
    }
}
