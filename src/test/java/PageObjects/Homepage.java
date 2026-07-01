package PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage extends BasePage{
	public Homepage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnkMyaccount;
	
	@FindBy (xpath="//a[normalize-space()='Register']")
	WebElement lnkMyRegister;
	
	@FindBy (xpath="//a[normalize-space()='Login']")
	WebElement lnkLogin;
	
	
	public void clickMyAccount()
	{
	    lnkMyaccount.click();
	    }
	public void clickRegister()
	{
		lnkMyRegister.click();
	}
	public void clickLogin() {
		lnkLogin.click();
	}
	
}
