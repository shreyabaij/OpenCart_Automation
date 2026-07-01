package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.Homepage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/* Data is valid-login success-testpass-logout
 * Data is valid --login failed -testfail
 * Data is invalid-- login success-test fail- logout
 * Data is invalid--login failed-test pass
 */
public class TC002_LoginDDT extends BaseClass {
	@Test(dataProvider= "LoginData", dataProviderClass=DataProviders.class,groups="datadriven")
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		logger.info("****starting of TC002_LoginDDTTest");
		try {
	
		//home page
		Homepage hp = new Homepage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//Login
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.login();
		
		//MyAccount 
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage  = macc.isMyAccountPageExists();
		

/* Data is valid-login success-testpass-logout
 *				-login failed -testfail
 * Data is invalid-- login success-test fail- logout
 * 				  --login failed-test pass
 */
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetPage== true) 
			{
				Assert.assertTrue(true);
				macc.clickLogout();
			}
		}
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetPage== true) 
			{
				Assert.assertTrue(false);
				macc.clickLogout();
			}
			else {
				Assert.assertTrue(true);
			}
		}}
		catch(Exception e)
		{
			Assert.fail();
			
		}
		logger.info("*******Finished TC002_LoginDDTTest***");
	}
}
