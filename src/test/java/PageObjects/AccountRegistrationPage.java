package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
	WebDriver driver;
	
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
		
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtFirstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtLastname;
	
	@FindBy(xpath="//input[@placeholder='E-Mail']")
	WebElement txtEmail;
	
	@FindBy (xpath ="//input[@id='input-telephone']")
	WebElement txtTelephone;
	
	@FindBy(xpath= "//input[@id='input-password']")
	WebElement txtPassword;
	
	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement txtConfirmPassword;
	
	@FindBy(xpath = "//input[@name='agree']")
	WebElement checkPolicy;
	
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement Continue;
	
	@FindBy (xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;
	
	public void setFirstName(String fname) {
		txtFirstname.sendKeys(fname);
		
	}
	public void setLastName(String lname){
		txtLastname.sendKeys(lname);
		
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	public void setTelephone(String tele) {
		txtTelephone.sendKeys(tele);
	}
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	public void setConfirmPassword(String pwd) {
		txtConfirmPassword.sendKeys(pwd);	
	}
	public void setPolicy() {
		checkPolicy.click();
		
	}
	public void ClickContinue() {
		Continue.click();
	}
	
	public String getConfirmationMsg()
	{
		try {
			return (msgConfirmation.getText());
			
		}
		catch(Exception e ) {
			return(e.getMessage());
		}
	}
}
