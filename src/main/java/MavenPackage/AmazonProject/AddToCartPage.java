package MavenPackage.AmazonProject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartPage {
	WebDriver driver;
	public AddToCartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span/a[@class='a-link-normal s-no-outline']") 
	List<WebElement> Products;
	
	public void ProductResult()
	{
		Products.get(0).click();
	}
	@FindBy(id="add-to-cart-button")
	WebElement Cart;
	public void AddtoCart()
	{
		Cart.click();
	}


}
