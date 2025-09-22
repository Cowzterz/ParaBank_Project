package parabank_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {
	WebDriver driver;
	
	@FindBy(name="username")
	WebElement userName;
	@FindBy(name="password")
	WebElement passWord;
	@FindBy(xpath="//input[@type='submit']")
	WebElement loginBtn;
	@FindBy(xpath="//h1[contains(text(), 'Accounts Overview')]")
	WebElement success;
	@FindBy(className="error")
	WebElement failure;
	
	public LoginPage(WebDriver p1) {
		driver = p1;
		PageFactory.initElements(driver, this);
	}
	
	public void Login(String name, String pass) {
		userName.sendKeys(name);
		passWord.sendKeys(pass);
		loginBtn.click();
	}
	
	public void ValidateLoginSuccess(String sucessMsg) {
		Assert.assertTrue(success.isDisplayed());
		Assert.assertEquals(success.getText(), sucessMsg);
	}
	
	public void ValidateLoginFailure(String failMsg) {
		Assert.assertTrue(failure.isDisplayed());
		Assert.assertEquals(failure.getText(), failMsg);
	}
}
