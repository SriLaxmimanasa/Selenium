package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseTest;

public class TC_LF_002 extends BaseTest
{
	@Test
	public void checkinvalidlogin()
	{
		HomePage hp= new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.enteremail(prop.getProperty("email1"));
		lp.enterpassword(prop.getProperty("password1"));
		lp.clicklogin();
		String expected_message=lp.checkerrormessage();
		String actual_message="No match for E-Mail Address and/or Password.";
		Assert.assertEquals(actual_message,expected_message);
	}
}

