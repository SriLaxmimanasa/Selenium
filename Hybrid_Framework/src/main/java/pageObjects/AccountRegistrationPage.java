package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage
{
	public AccountRegistrationPage(WebDriver driver)
    {
        super(driver);
    }

    //element locators

    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement txtFirstName;

    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement txtLastName;

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmail;

    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement txtTelephone;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtPassword;

    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement txtConfirmPassword;

    @FindBy(xpath = "//input[@name='agree']")
    WebElement btnAgree;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;
    
    @FindBy(xpath="/html/body/div[2]/div/div/h1")
    WebElement message;
    
    @FindBy(xpath="//*[@id=\"content\"]/form/fieldset[3]/div/div/label[1]")
    WebElement yes;

    //Action class

    public void setTxtFirstName(String firstName)
    {
        txtFirstName.sendKeys(firstName);
    }
    public void setTxtLastName(String lastName)
    {
        txtLastName.sendKeys(lastName);
    }
    public void setTxtEmail(String email)
    {
        txtEmail.sendKeys(email);
    }
    public void setTxtTelephone(String telephone)
    {
        txtTelephone.sendKeys(telephone);
    }
    public void setTxtPassword(String password)
    {
        txtPassword.sendKeys(password);
    }
    public void setTxtConfirmPassword(String confirmPassword)
    {
        txtConfirmPassword.sendKeys(confirmPassword);
    }
    public void setBtnAgree()
    {
        btnAgree.click();
    }
    public void setBtnContinue()
    {
        btnContinue.click();
    }
    public void confirmessage()
    {
    	message.isDisplayed();
    }
    public void subscribe()
    {
    	yes.click();
    }

}
