package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ForgotpasswordPage extends BasePage
{

	public ForgotpasswordPage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	@FindBy(id="input-email")
	WebElement email_id;
	
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div[2]/input")
	WebElement continue_button;
	
	
	
	public void enteremail(String email)
	{
		email_id.sendKeys(email);
	}
	
	public void clickcontinue()
	{
		continue_button.click();
	}
	

}
