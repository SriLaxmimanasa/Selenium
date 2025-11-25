package testCases;


//import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseTest;

public class TC_LF_005 extends BaseTest
{
	@Test
	public void checkwithnull()
	{
		HomePage hp= new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.enteremail("");
		lp.enterpassword("");
		lp.clicklogin();
		lp.checkerrormessage();
		//String actual_message="No match for E-Mail Address and/or Password.";
		//Assert.assertEquals(actual_message,expected_message);
	}
}

