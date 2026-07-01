package tests;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import models.RegisterUserData;
import pages.HomePage;
import pages.RegisterPage;

public class Register_user extends TestBase{
	
   RegisterPage registerObject;
   HomePage homeObject;
   
	@Test
	public void testRegister_User() throws InterruptedException {
		
		registerObject = new RegisterPage(driver);
		homeObject = new HomePage(driver);

		Assert.assertEquals(registerObject.isHomePageVisible.getText(), "Full-Fledged practice website for Automation Engineers");

		homeObject.openRegisterPage();
		
		Assert.assertEquals(registerObject.newUserSignUpVisable.getText(), "New User Signup!");

		String email =
			    "fatma" + System.currentTimeMillis() + "@gmail.com";

			registerObject.userCanRegister("Fatma Elzhraaa", email);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(
		        registerObject.enterAccountVisable));
		
		Assert.assertEquals(registerObject.enterAccountVisable.getText(), "ENTER ACCOUNT INFORMATION");

		RegisterUserData user = new RegisterUserData(
			    "Fatma@123",
			    "15",
			    "May",
			    "2002",
			    "Fatma",
			    "Elzhraa",
			    "ITI",
			    "Shoubra",
			    "Cairo",
			    "India",
			    "Egypt",
			    "Cairo",
			    "32511",
			    "01012345678"
			);
	    registerObject.completeRegistration(user);
        registerObject.clickCreateAccount();
        
	    Assert.assertEquals(registerObject.accountCreatedVisable.getText(),
	            "ACCOUNT CREATED!");
	    
	    registerObject.clickContinue();
//	    String currentUrl = driver.getCurrentUrl();
//
//	    if(currentUrl.contains("google_vignette")) {
//	        driver.navigate().back();
//	    }
//	    System.out.println(driver.getCurrentUrl());
//	    System.out.println(driver.getPageSource().contains("Logged in as"));     

	    Assert.assertTrue(registerObject.loggedInAsUserVisable.getText()
	            .contains("Fatma"));
	    
	    System.out.println(registerObject.loggedInAsUserVisable.getText());

	    registerObject.clickDeleteAccount();
	    System.out.println(
	    	    registerObject.accountDeletedVisable.getText()
	    	);
	    Assert.assertEquals(registerObject.accountDeletedVisable.getText(),
	            "ACCOUNT DELETED!");

	    registerObject.clickContinue();

}
}