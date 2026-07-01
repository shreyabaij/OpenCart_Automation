package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.Homepage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	@Test(groups={"Regression", "Master"})
	public void verify_login() {
		logger.info("****starting of TC002_LoginTest");
		
		//home page
				Homepage hp = new Homepage(driver);
				hp.clickMyAccount();
				hp.clickLogin();
		
				//Login
				LoginPage lp = new LoginPage(driver);
				lp.setEmail(p.getProperty("email"));
				lp.setPassword(p.getProperty("password"));
				lp.login();
				
				//MyAccount 
				MyAccountPage macc = new MyAccountPage(driver);
				boolean targetPage  = macc.isMyAccountPageExists();
				Assert.assertTrue(targetPage);//Assert.assertEquals(targetPage, true,"Login Fail");
				
				logger.info("*******Finished TC002_LoginTest***");
				
	}
}
