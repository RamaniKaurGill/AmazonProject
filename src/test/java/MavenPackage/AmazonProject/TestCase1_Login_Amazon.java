package MavenPackage.AmazonProject;
import org.testng.annotations.Test;

public class TestCase1_Login_Amazon extends BaseClass
{

	@Test
	public void withValidCredentails() throws InterruptedException
	{
		HomePage homepage=new HomePage(driver);
		homepage.hoverOverAccountAndList(driver);
		homepage.signinforlogin();
		Thread.sleep(3000);
		/**/
		LoginPage LoginPage = new LoginPage(driver);
		LoginPage.Username();
//		LoginPage.continuebutton();
		LoginPage.password();
		LoginPage.SignInButton();
	}
		
}
/*
 * 
        SearchProduct SearchProduct = new SearchProduct(driver);
		SearchProduct.hoverOverAccountAndList(driver);
		SearchProduct.signinforlogin();
		SearchProduct.Username();
		SearchProduct.password();
		SearchProduct.SignInButton();
		SearchProduct.Searchbox();
		SearchProduct.Searchbutton();
 * 
 * 
 */
