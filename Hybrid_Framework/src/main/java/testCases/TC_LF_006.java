package testCases;


import org.testng.Assert;
//import org.testng.Assert;
import org.testng.annotations.Test;


import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseTest;

public class TC_LF_006 extends BaseTest
{
	@Test
	public void clickforgotpasswordlink()
	{
		HomePage hp= new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.clickforgotpassword();
		
		Assert.assertTrue(true);

		
	
		
	}
}

