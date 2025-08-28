package MavenPackage.AmazonProject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchProduct {
	
	WebDriver driver;
	public SearchProduct(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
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
	//Searchbox
	
	@FindBy(id="twotabsearchtextbox")
	WebElement Searchbox;
	public void Searchbox()
	{
		Searchbox.sendKeys("Shoe");
	}
	//Searchbutton
	
	@FindBy(id="nav-search-submit-button")
	WebElement Searchbutton;
	public void Searchbutton()
	{
		Searchbutton.click();
	}

}
