package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.ContactUsPage;
import pages.HomePage;
import pages.RegisterPage;

public class ContactUs extends TestBase{
	
	   ContactUsPage contactUsObject;
	   HomePage homeObject;
	   
		@Test
		public void testRegister_User() throws InterruptedException {
			
			contactUsObject = new ContactUsPage(driver);
			homeObject = new HomePage(driver);
			Assert.assertEquals(contactUsObject.isHomePageVisible.getText(), "Full-Fledged practice website for Automation Engineers");
			homeObject.openContactUsPage();
			Assert.assertEquals(contactUsObject.isContactUsVisible.getText(), "GET IN TOUCH");
			contactUsObject.userCanContact(
			            "Fatma",
			            "fatma@test.com",
			            "Test Subject",
			            "This is a test message");
			System.out.println("1111111111");

			String filePath = System.getProperty("user.home")
			        + "\\OneDrive\\سطح المكتب\\test.txt.txt";
			System.out.println("22222222222");

			contactUsObject.uploadAttachment(filePath);
			System.out.println("33333333333");

			contactUsObject.submitContactForm();

			    Assert.assertEquals(contactUsObject.successMsg.getText(), "Success! Your details have been submitted successfully.");

			    contactUsObject.returnToHomePage();

			    contactUsObject.returnToHomePage();

			    Assert.assertTrue(
			            contactUsObject.isHomePageVisible.isDisplayed());

}
		}
