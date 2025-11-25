package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	public MyAccountPage(WebDriver driver)
	{
		super(driver);
		
	}

	@FindBy(xpath="/html/body/div[2]/div/div/h2[1]")
	WebElement targetmessage;
	
	@FindBy(xpath="/html/body/div[2]/div/aside/div/a[13]")
    WebElement logout;
	
	public boolean istargetmessagedisplayed()
	{
		return targetmessage.isDisplayed();
	}
	
	public void clicklogout()
	{
		logout.click();
	}
}
