package MavenPackage.AmazonProject;

import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase1 
{
public static void main(String[] args) {
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://mvnrepository.com/artifact/org.testng/testng/7.10.2");
}
}
