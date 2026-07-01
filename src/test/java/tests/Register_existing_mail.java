package tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;

public class Register_existing_mail extends TestBase{
	
	   RegisterPage registerObject;
	   HomePage homeObject;
	   
	   @Test
		public void Test_Register_existing_mail() throws InterruptedException {
		   
			registerObject = new RegisterPage(driver);
			homeObject = new HomePage(driver);

			Assert.assertEquals(registerObject.isHomePageVisible.getText(), "Full-Fledged practice website for Automation Engineers");

			homeObject.openRegisterPage();
			
			Assert.assertEquals(registerObject.newUserSignUpVisable.getText(), "New User Signup!");
			registerObject.userCanRegister("abdelrahman","abdelrahmanosama769@gmail.com");
			Assert.assertEquals(registerObject.emailExisttMessage.getText(), "Email Address already exist!");
	   }
	   
}
