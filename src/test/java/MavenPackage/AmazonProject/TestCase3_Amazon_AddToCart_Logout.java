package MavenPackage.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class TestCase3_Amazon_AddToCart_Logout extends BaseClass
{
	@Test
	public void AddTocart()
	{
//			HomePage
		
			HomePage homepage=new HomePage(driver);
			homepage.hoverOverAccountAndList(driver);
			homepage.signinforlogin();
			
//			LoginPage
			
			LoginPage LoginPage = new LoginPage(driver);
			LoginPage.Username();
			/*LoginPage.continuebutton();*/
			LoginPage.password();
			LoginPage.SignInButton();
			
//			SearchProduct
			SearchProduct SearchProduct = new SearchProduct(driver);
			SearchProduct.Searchbox();
			SearchProduct.Searchbutton();
			
//	  		AddTocart
			AddToCartPage AddToCart = new AddToCartPage(driver);
			AddToCart.ProductResult();
			AddToCart.AddtoCart();
	}
}
