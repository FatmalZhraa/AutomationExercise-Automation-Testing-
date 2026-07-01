package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends PageBase {
	
	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(linkText = "Signup / Login")
	WebElement loginOrRegisterBtn;
	
	@FindBy(linkText = "Contact us")
	WebElement ContactUsBtn;
	
	public void openLoginPage() {
		loginOrRegisterBtn.click();
	}
	
	public void openRegisterPage() {
		loginOrRegisterBtn.click();
	}
	public void openContactUsPage() {
		ContactUsBtn.click();
	}
}
