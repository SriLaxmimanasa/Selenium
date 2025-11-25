package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTest;
import utilities.DataProviders;

public class TC_002_LoginPageDT extends BaseTest
{
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class)
	 public void checklogin(String email,String pass,String exp)
	 {
		HomePage hp = new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.enteremail(email);
		lp.enterpassword(pass);
		lp.clicklogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean target_message=macc.istargetmessagedisplayed();
		
		
		//logic
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(target_message==true)
			{
				macc.clicklogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
				
			if(exp.equalsIgnoreCase("Invalid"))
			{
				if(target_message==false)
				{
					Assert.assertTrue(false);
				}
				else
				{
					macc.clicklogout();
					Assert.assertTrue(true);
				}
			}
		}
	 }

}
