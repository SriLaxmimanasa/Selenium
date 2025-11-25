package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseTest;

public class TC001_AccountRegistrationTest extends BaseTest
{
	@Test
    public void AccountRegistrationTest() throws InterruptedException
    {
		try 
		{
			logger.info("**** start****");
	        HomePage homePage = new HomePage(driver); // this is needed to get the method from homepage
	        homePage.ClickMyAccount();
	        logger.info("click on account page");
	        homePage.ClickRegister();

	        AccountRegistrationPage AP = new AccountRegistrationPage(driver);
	        AP.setTxtFirstName("Sri");
	        AP.setTxtLastName("Manasa");
//	        AP.setTxtEmail(randomString()+"@gmail.com");
//	        AP.setTxtTelephone(randomNumber());
//	        String pass=randompassword();
//	        AP.setTxtPassword(pass);
//	        AP.setTxtConfirmPassword(pass);
	        AP.setBtnAgree();
	        AP.setBtnContinue();
	        AP.confirmessage();
			
		}
		catch(Exception e)
		{
			logger.error("Test case failed");
			Assert.fail();
		}
		
    }
}
