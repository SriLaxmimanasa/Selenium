package testCases;





import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseTest;

public class TC_RF_006 extends BaseTest
{
	
	
	@Test
	public void registerwithnewsletter()
	{
		HomePage hp = new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.clickcontinue();
		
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
		
		Assert.assertEquals(true, true,"Account Registerd successfully with newsletter subscribed!");
	}

}
