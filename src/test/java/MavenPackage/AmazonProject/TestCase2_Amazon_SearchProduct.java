package MavenPackage.AmazonProject;

import org.testng.annotations.Test;

public class TestCase2_Amazon_SearchProduct extends BaseClass{
@Test
public void SearchProduct()
{
//HomePage
	
	HomePage homepage=new HomePage(driver);
	homepage.hoverOverAccountAndList(driver);
	homepage.signinforlogin();
	
//LoginPage
	
	LoginPage LoginPage = new LoginPage(driver);
	LoginPage.Username();
	/*LoginPage.continuebutton();*/
	LoginPage.password();
	LoginPage.SignInButton();
	
//	SearchProduct
	SearchProduct SearchProduct = new SearchProduct(driver);
	SearchProduct.Searchbox();
	SearchProduct.Searchbutton();
}

}
