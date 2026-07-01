package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObjects.AccountRegistrationPage;
import PageObjects.Homepage;
import testBase.BaseClass;

public class TC001_AccountRegistertaionTest extends BaseClass{
	
	@Test(groups={"Sanity","Master"})
	public void verify_account() {
		logger.info("*****Starting TC001_AccountRegistertaionTest*****");
		try {
		Homepage hp = new Homepage(driver);
		hp.clickMyAccount();
		logger.info("Clicking Account page");
		hp.clickRegister();
		logger.info("Clicking Register page");
		
		AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
		logger.info("Users details");	
		
		//regPage.setFirstName("Winter");
			regPage.setFirstName(randomeString().toUpperCase());
			//regPage.setLastName("Season");
			regPage.setLastName(randomeString().toUpperCase());
			//regPage.setEmail("winter@gmail.com");//randomly generated the email
			regPage.setEmail(randomeString()+"@gmail.com");
			//regPage.setTelephone("1234567890");
			regPage.setTelephone(randomeNumber());
			
			
			String password = randomeAlphaNumeric();
			regPage.setPassword(password);
			regPage.setConfirmPassword(password);
			regPage.setPolicy();
			regPage.ClickContinue();
			logger.info("Validating expecting messages.........");
			String confmsg = regPage.getConfirmationMsg();
			
			Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		catch(Exception e) 
		{
			logger.error("Test Failed...");
			logger.debug("Debug logs.......");
			Assert.fail();
		}
		logger.info("**********Finished TC001_AccountRegistertaionTest******* ");
		}
	
		
}


