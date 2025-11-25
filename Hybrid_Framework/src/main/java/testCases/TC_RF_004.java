package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseTest;

public class TC_RF_004 extends BaseTest
{
	@Test
	public void checkemptycontinue()
	{
		HomePage hp= new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickRegister();
		
		AccountRegistrationPage ap= new AccountRegistrationPage(driver);
		ap.setTxtFirstName("");
		ap.setTxtLastName("");
		ap.setTxtEmail("");
		ap.setBtnAgree();
		ap.setBtnContinue();
		
		Assert.assertTrue(false);
	}
}
