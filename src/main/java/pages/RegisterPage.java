package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import models.RegisterUserData;
public class RegisterPage extends PageBase  {

	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(name="name")
	WebElement nametxt;
	
	@FindBy(css = "input[data-qa='signup-email']")
	WebElement emailtxt;
	
	@FindBy(xpath = "//button[@data-qa='signup-button']")
	public WebElement signUpBtn;
	
	@FindBy(xpath="/html/body/section[1]/div/div/div/div/div/div[1]/div[1]/h2")
	public WebElement isHomePageVisible;
	
	@FindBy(xpath="/html/body/section/div/div[1]/div[3]/div/h2")
	public WebElement newUserSignUpVisable;
	
	@FindBy(xpath="/html/body/section/div/div[1]/div/div/h2/b")
	public WebElement enterAccountVisable;

	@FindBy(id="id_gender1")
	WebElement titleMr;
	
	@FindBy(xpath="//*[@id=\"id_gender2\"]")
	WebElement titleMrs;

	@FindBy(xpath="//*[@id=\"password\"]")
	WebElement password;

	@FindBy(id="days")
	WebElement dayDropdown;

	@FindBy(id="months")
	WebElement monthDropdown;

	@FindBy(id="years")
	WebElement yearDropdown;

	@FindBy(id="newsletter")
	WebElement newsletterCheckbox;

	@FindBy(id="optin")
	WebElement specialOffersCheckbox;

	@FindBy(id="first_name")
	WebElement firstName;

	@FindBy(id="last_name")
	WebElement lastName;

	@FindBy(id="company")
	WebElement company;

	@FindBy(id="address1")
	WebElement address1;

	@FindBy(id="address2")
	WebElement address2;

	@FindBy(id="country")
	
	WebElement countryDropdown;

	@FindBy(id="state")
	WebElement state;

	@FindBy(id="city")
	WebElement city;

	@FindBy(id="zipcode")
	WebElement zipcode;

	@FindBy(id="mobile_number")
	WebElement mobileNumber;

	@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div/div/form/button")
	WebElement createAccountBtn;
	
	@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div/h2/b")
	public WebElement accountCreatedVisable;
	
	@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div/div/a")
    WebElement continueBtn;

	@FindBy(xpath = "//a[contains(text(),'Logged in as')]")
    public WebElement loggedInAsUserVisable;

    @FindBy(xpath = "//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[5]/a")
    WebElement deleteAccountBtn;

    @FindBy(xpath = "//*[@id=\"form\"]/div/div[1]/div/h2/b")
    public WebElement accountDeletedVisable;
    
    @FindBy(xpath ="//*[@id=\"form\"]/div/div/div[3]/div/form/p")
    public WebElement emailExisttMessage;

	public void userCanRegister(String name, String email) {
		nametxt.sendKeys(name);
		emailtxt.sendKeys(email);
		
		signUpBtn.click();
	}
public void completeRegistration(RegisterUserData user) {

    titleMrs.click();

    password.sendKeys(user.getPassword());

    new Select(dayDropdown).selectByVisibleText(user.getDay());
    new Select(monthDropdown).selectByVisibleText(user.getMonth());
    new Select(yearDropdown).selectByVisibleText(user.getYear());

    newsletterCheckbox.click();
    specialOffersCheckbox.click();

    firstName.sendKeys(user.getFirstName());
    lastName.sendKeys(user.getLastName());
    company.sendKeys(user.getCompany());

    address1.sendKeys(user.getAddress1());
    address2.sendKeys(user.getAddress2());

    new Select(countryDropdown).selectByVisibleText(user.getCountry());

    state.sendKeys(user.getState());
    city.sendKeys(user.getCity());
    zipcode.sendKeys(user.getZipcode());

    mobileNumber.sendKeys(user.getMobileNumber());

}

public void clickCreateAccount() {
    createAccountBtn.click();
}

public void clickContinue() {
    continueBtn.click();
}

public void clickDeleteAccount() {
    deleteAccountBtn.click();
}
public void signupClick() {
	signUpBtn.click();
}

}
