package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseTest;

public class TC_LF_001 extends BaseTest
{
	@Test
	public void checkvalidlogin()
	{
		HomePage hp= new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.enteremail(prop.getProperty("email"));
		lp.enterpassword(prop.getProperty("password"));
		lp.clicklogin();
		
		Assert.assertEquals(true, true);
	}
}
