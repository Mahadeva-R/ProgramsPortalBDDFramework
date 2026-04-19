package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.ParticipantPageUtility;

import static constants.ProgramsAppConstants.BATCH_OPTION_BY_VALUE;

public class ParticipantsPage {

    WebDriver driver;

    @FindBy(name = "batch")
    private WebElement selectBatchDropDown;

    @FindBy(tagName = "h2")
    private WebElement pageHeaderElement;

    @FindBy(xpath = "//div[contains(@class,'col-sm-')]/button[@class='uui-button blue']")
    private WebElement addParticipantButton;

    @FindBy(xpath = "//input[@type='search']")
    private WebElement searchTextField;

    public ParticipantsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getPageHeader() {
        String pageHeader = pageHeaderElement.getText();
        return pageHeader;
    }

    public AddParticipantPage selectBatchAndNavigateToAddParticipantPage() {
        ParticipantPageUtility.selectParticipantBatchByValue(selectBatchDropDown, BATCH_OPTION_BY_VALUE);
        addParticipantButton.click();
        return new AddParticipantPage(driver);
    }

    public SearchParticipantPage navigateToSearchPage() {
        ParticipantPageUtility.selectParticipantBatchByValue(selectBatchDropDown, BATCH_OPTION_BY_VALUE);
        return new SearchParticipantPage(driver);
    }

    public SearchParticipantPage refreshThePageAndNavigateToSearchPage() {
        driver.navigate().refresh();
        ParticipantPageUtility.selectParticipantBatchByValue(selectBatchDropDown, BATCH_OPTION_BY_VALUE);
        return new SearchParticipantPage(driver);
    }
}
