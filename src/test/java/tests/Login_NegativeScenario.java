package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;

public class Login_NegativeScenario extends TestBase{
	LoginPage loginObject ;
	HomePage homeObject ;
	
	@Test (priority = 1)
	public void testLogin_CorrectUsernameAndNotMatchingPassword() throws InterruptedException {
		
		loginObject = new LoginPage(driver);
		homeObject = new HomePage(driver);
				
		homeObject.openLoginPage();
		
		Assert.assertEquals(loginObject.loginMessage.getText(), "Login to your account");

		loginObject.userCanLogin("abdelrahmanosama7@gmail.com","a123456789");
		Assert.assertEquals(loginObject.emailOrPasswordIncorrectMessage.getText(), "Your email or password is incorrect!");
		Assert.assertEquals(loginObject.loginMessage.getText(), "Login to your account");
	}
	@Test (priority = 2, dependsOnMethods = {"testLogin_CorrectUsernameAndNotMatchingPassword"})
	public void testLogin_InCorrectUsername() throws InterruptedException {
		loginObject = new LoginPage(driver);
		homeObject = new HomePage(driver);
				
		homeObject.openLoginPage();
		
		Assert.assertEquals(loginObject.loginMessage.getText(), "Login to your account");

		loginObject.userCanLogin("abdelrahmanosama769@gmail.com","1234");
		Assert.assertEquals(loginObject.emailOrPasswordIncorrectMessage.getText(), "Your email or password is incorrect!");

		Assert.assertEquals(loginObject.loginMessage.getText(), "Login to your account");
	}
}
