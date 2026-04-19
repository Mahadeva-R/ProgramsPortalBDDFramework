package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import constants.ProgramsAppConstants;
import utilities.WaitUtility;

public class SignInPage {

    WebDriver driver;

    @FindBy(id = "exampleInputEmail1")
    private WebElement userEmailTextField;

    @FindBy(id = "exampleInputPassword1")
    private WebElement passwordTextField;

    @FindBy(id = "form_submit")
    private WebElement submitButton;

    public SignInPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public ProgramsHomePage signInToApplication(String userEmail, String password) {
        userEmailTextField.sendKeys(userEmail);
        passwordTextField.sendKeys(password);
        WaitUtility.waitForElement(driver, submitButton).click();
        return new ProgramsHomePage(driver);
    }
}
