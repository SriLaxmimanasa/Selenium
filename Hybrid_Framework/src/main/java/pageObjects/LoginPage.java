package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	@FindBy(id="input-email")
	WebElement email_key;

	@FindBy(id="input-password")
	WebElement password_key;
	
	@FindBy(xpath="/html/body/div[2]/div/div/div/div[2]/div/form/input")
	WebElement login_button;
	
	@FindBy(xpath="//*[@id=\"account-login\"]/div[1]")
	WebElement error_message;
	
	@FindBy(xpath="/html/body/div[2]/div/div/div/div[1]/div/a")
	WebElement continue_button;
	
	@FindBy(xpath="//*[@id=\"content\"]/div/div[2]/div/form/div[2]/a")
	WebElement forgot_password;
	
	public void enteremail(String email)
	{
		email_key.sendKeys(email);
	}
	
	public void enterpassword(String password)
	{
		password_key.sendKeys(password);
	}
	
	public void clicklogin()
	{
		login_button.click();
	}
	public void clickcontinue()
	{
		continue_button.click();
	}
	public  String checkerrormessage()
	{
		String message=error_message.getText();
		return message;
	}
	public void clickforgotpassword()
	{
		forgot_password.click();
	}
}

