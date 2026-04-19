package stepdefinitions;

import apirequest.ReadParticipantDetailsUsingAPI;
import driversfactory.BrowsersList;
import driversfactory.DriverFactory;
import exceptions.BrowserNotSupportedException;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Cookie;
import jdbcconnectivity.ReadParticipantDetailsUsingJDBC;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pageObjects.*;
import utilities.ParticipantPageUtility;

import java.io.IOException;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static constants.ProgramsAppConstants.PARTICIPANT_EMAIL;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestProgramsPortal {

    public WebDriver driver;
    Logger log;
    SignUpPage signup;
    SignInPage signInPage;
    SearchParticipantPage searchParticipantPagePage;
    ProgramsHomePage programsHomePage;
    ParticipantsPage participantPage;
    AddParticipantPage addParticipantPage;
    EditParticipantInfoPage editParticipantPage;
    DeleteParticipantInfoPage deleteParticipantInfoPage;
    SoftAssert softAssert;

    @Before(order = 1)
    public void setUp() throws BrowserNotSupportedException {
        log = LogManager.getLogger(TestProgramsPortal.class);
        log.info("Launching chrome browser : ");
        driver = DriverFactory.getDriverInstance(BrowsersList.CHROME);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
    }

    @Before(order = 2)
    public void pageInstances(){
        softAssert = new SoftAssert();
        signup = new SignUpPage(driver);
        signInPage = new SignInPage(driver);
        programsHomePage = new ProgramsHomePage(driver);
        participantPage = new ParticipantsPage(driver);
        searchParticipantPagePage = new SearchParticipantPage(driver);
        addParticipantPage = new AddParticipantPage(driver);
        editParticipantPage = new EditParticipantInfoPage(driver);
        deleteParticipantInfoPage = new DeleteParticipantInfoPage(driver);
    }
    @After
    public void browserClosure(){
        log.info("Closing Browser : ");
        driver.quit();
    }

    @Given("User in the chrome browser and launch the application by using URL {string}")
    public void userOpensURL(String AppURL) {
        signup.openProgramsPortalWebApplication(AppURL);
    }

    @When("user SignUp to application by entering Email as {string} and password as {string}")
    public void signUpToApplication(String userEmail, String password) throws InterruptedException {
        signup.signUpToProgramsApplication(userEmail, password);
    }
    @And("user SignIn to application by entering Email as {string} and password as {string}")
    public void signInToApplication(String userEmail, String password)  {

        signInPage.signInToApplication(userEmail, password);
    }

    @Then("page title should be {string}")
    public void verifyPageTitle(String expectedPageTitle) {
        Assert.assertEquals(programsHomePage.getPageTitle(), expectedPageTitle);
    }

    @When("User clicks on menu options and navigate to participant page and select batch as Testings")
    public void selectBatch() {
        programsHomePage.navigateToParticipantPage();
    }

    @Then("Participant page should be displayed and should contain header as {string}")
    public void verifyPageHeader(String expectedPageHeader) {
        Assert.assertEquals(participantPage.getPageHeader(), expectedPageHeader);
    }

    @When("User click on AddParticipant button and enter all the mandatory fields with valid values.")
    public void addParticipantInformation(DataTable dataTable) throws InterruptedException {

      List<Map<String, String>> participantData = dataTable.asMaps(String.class,String.class);
        participantPage.selectBatchAndNavigateToAddParticipantPage();
        log.info("Adding Participant data : ");

        for (Map<String,String> data : participantData) {
            addParticipantPage.addParticipantName(data.get("participantName")).addParticipantEmail(data.get("participantEmail"))
                    .addParticipantGender(data.get("gender")).addParticipantStatus(data.get("status"))
                    .addParticipantFacultyStatus(data.get("isFaculty")).addParticipantCollegeName(data.get("collegeName"))
                    .addParticipantMobileNumber(data.get("mobile"));
        }
    }
    @And("click on save button")
    public void addCompleteDetailsAndClickOnSaveButton() throws InterruptedException {
        addParticipantPage.clickOnSaveButton();
    }
    @Then("{string} message should be displayed  and take screenshot as {string}")
    public void verifySuccessPopUpMessage(String expectedSuccessfulMessage,String screenShotFileName) throws IOException {
      String actualSuccessMessage =  addParticipantPage.getSuccessMessage();
        ParticipantPageUtility.takeScreenshot(driver,screenShotFileName);
      log.info("Success Message : "+actualSuccessMessage);
      Assert.assertTrue(actualSuccessMessage.contains(expectedSuccessfulMessage));
    }

    @When("User will search the participant by using participant email as {string} and take screenshot as {string}")
    public void readParticipantDataFromUI(String participantEmail, String screenShotFileName) throws Exception {
        participantPage.navigateToSearchPage();
        searchParticipantPagePage.searchParticipant(participantEmail);
        ParticipantPageUtility.takeScreenshot(driver,screenShotFileName);
    }

    @Then("verify participant data in API and DataBase")
    public void verifyParticipantDataInAPIAndDataBase() throws Exception {
        List<String> expectedParticipantInfoFromUI = searchParticipantPagePage.getParticipantInfoFromUI();
        List<String> actualParticipantInfoFromAPI = ReadParticipantDetailsUsingAPI.getParticipantDetailsUsingAPI();
        List<String> actualParticipantInfoFromJDBC = ReadParticipantDetailsUsingJDBC.getParticipantInfo();

        log.info("Reading Participant data from UI,API and DataBase :");
        log.info("API : " + actualParticipantInfoFromAPI);
        log.info("UI : " + expectedParticipantInfoFromUI);
        log.info("JDBC : " + actualParticipantInfoFromJDBC);

        log.info("Validating Participant data : ");
        softAssert.assertEquals(actualParticipantInfoFromAPI, expectedParticipantInfoFromUI);
        softAssert.assertEquals(actualParticipantInfoFromJDBC, expectedParticipantInfoFromUI);
        softAssert.assertAll();
    }

    @When("User will search the participant by using participant email as {string} and click on edit participants icon")
    public void traverseToEditParticipantPage(String participantEmail) throws Exception {
        participantPage.navigateToSearchPage().navigateToEditParticipantPage(participantEmail);
    }

    @And("User modify the participantName as {string}, facultyStatus as {string}, mobileNumber as {string} and click on save button and take screenshot as {string}")
    public void modifyParticipantData(String participantName, String facultyStatus, String mobileNumber,String screenShotFileName) throws Exception {
        log.info("Modifying participant information : ");
        editParticipantPage = new EditParticipantInfoPage(driver);
        editParticipantPage.editParticipantName(participantName).editParticipantFacultyStatus(facultyStatus)
                .editParticipantMobileNumber(mobileNumber).clickOnSaveButton();
        ParticipantPageUtility.takeScreenshot(driver,screenShotFileName);
        participantPage.refreshThePageAndNavigateToSearchPage();
        searchParticipantPagePage.searchParticipant(PARTICIPANT_EMAIL);
    }

    @When("User will search the participant by using participant email as {string} and click on delete participant icon")
    public void traverseToDeleteParticipantPage(String participantEmail) throws Exception {
        log.info("Deleting participant information : ");
        participantPage.navigateToSearchPage().navigateToDeleteParticipantInfoPage(participantEmail);
    }

    @And("user will click on delete button")
    public void userWillClickOnDeleteButton() throws InterruptedException {
        deleteParticipantInfoPage.deleteParticipantInformation();
    }

    @And("User will search the participant by using participant email as {string} and empty table should be displayed with message {string}")
    public void checkDeletedParticipantData(String participantEmail, String expectedEmptyTableMessage) throws Exception {
        String actualEmptyTableMessage = searchParticipantPagePage.getEmptyTableMessage(participantEmail);
        Assert.assertEquals(actualEmptyTableMessage,expectedEmptyTableMessage);

        Actions action = new Actions(driver);
        Cookie someCookie = new Cookie.Builder("some_cookie", "some_value").setSecured(true).build();
        given().cookie(someCookie).when().get("/cookie").then().assertThat().body(equalTo("x"));

    }

}
//https://git.epam.com/mahadeva_r/rd-training.git  https://git.epam.com/mahadeva_r/rd-training/-/tree/master/Module8%20Automation%20Framework(BDD)/automateProgramsPortal_UsingBDDFramework