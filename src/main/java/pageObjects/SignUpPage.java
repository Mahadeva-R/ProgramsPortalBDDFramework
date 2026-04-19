package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import constants.ProgramsAppConstants;
import utilities.WaitUtility;

public class SignUpPage {

    WebDriver driver;

    @FindBy(id = "exampleInputEmail1")
    private WebElement userEmailTextField;

    @FindBy(id = "exampleInputPassword1")
    private WebElement passwordTextFiled;

    @FindBy(id = "form_submit")
    private WebElement submitButton;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openProgramsPortalWebApplication(String AppURL) {
        driver.get(AppURL);
    }

    public SignInPage signUpToProgramsApplication(String userEmail, String password) {
        userEmailTextField.sendKeys(userEmail);
        passwordTextFiled.sendKeys(password);
        WaitUtility.waitForElement(driver, submitButton).click();
        return new SignInPage(driver);
    }
}