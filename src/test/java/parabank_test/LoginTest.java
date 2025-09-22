package parabank_test;

import org.testng.annotations.Test;

import parabank_pages.LoginPage;

public class LoginTest extends BaseClass{
	@Test
	public void LoginSuccess() {
		LoginPage page1 = new LoginPage(driver);
		String username = "jametest";
		String password = "jametest";
		
		page1.Login(username, password);
		page1.ValidateLoginSuccess("Accounts Overview");
	}
	@Test
	public void LoginFailure() {
		LoginPage page1 = new LoginPage(driver);
		String username = "jametest";
		String password = "test";
		
		page1.Login(username, password);
		page1.ValidateLoginFailure("The username and password could not be verified.");
	}
}
