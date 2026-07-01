package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;

public class Login_happyScenario extends TestBase{
	LoginPage loginObject ;
	HomePage homeObject ;
	
	@Test
	public void testLogin_CorrectUsernameAndMatchingPassword() throws InterruptedException {
		loginObject = new LoginPage(driver);
		homeObject = new HomePage(driver);
				
		homeObject.openLoginPage();
		
		Assert.assertEquals(loginObject.loginMessage.getText(), "Login to your account");

		loginObject.userCanLogin("abdelrahmanosama769@gmail.com","a123456789");
		
		Assert.assertTrue(loginObject.logoutBtn.isEnabled());
		
		loginObject.userCanlogout();
		
		Assert.assertEquals(loginObject.loginMessage.getText(), "Login to your account");
	}
}