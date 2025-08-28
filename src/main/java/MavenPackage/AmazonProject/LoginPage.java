package MavenPackage.AmazonProject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver driver;
	//Step 3 -> Calling Constructor to Intialize 
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="email")
	WebElement username;
	
	public void Username()
	{
		username.sendKeys("6284314107"+Keys.ENTER);
	}
	
//	@FindBy(id="continue")
//	WebElement continuebutton;
//	
//	public void continuebutton() 
//	{
//		continuebutton.click();
//	}
	
	@FindBy(name="password")
	WebElement pwd;
	
	public void password()
	{
		pwd.sendKeys("Muff!n54");
	}
	
	@FindBy(id="auth-signin-button")
	WebElement SignInButton;
	
	public void SignInButton()
	{
		SignInButton.click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
