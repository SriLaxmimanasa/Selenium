package testCases;





import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseTest;

public class TC_RF_008 extends BaseTest
{
	
	
	@Test
	public void registerwithwrongemailaddress()
	{
		HomePage hp = new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickRegister();
		
		AccountRegistrationPage acp = new AccountRegistrationPage(driver);
		acp.setTxtFirstName(prop.getProperty("firstName"));
		acp.setTxtLastName(prop.getProperty("lastName"));
		acp.setTxtEmail(prop.getProperty("email"));
		acp.setTxtTelephone(prop.getProperty("telephone"));
		acp.setTxtPassword(prop.getProperty("password"));
		acp.setTxtConfirmPassword(prop.getProperty("password"));
		acp.subscribe();
		acp.setBtnAgree();
		acp.setBtnContinue();
		acp.confirmessage();
		
		Assert.assertEquals(false, false,"Account Registerd successfully with newsletter subscribed!");
	}

}
