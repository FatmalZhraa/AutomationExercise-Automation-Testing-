package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContactUsPage extends PageBase{
	
	public ContactUsPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="/html/body/section[1]/div/div/div/div/div/div[1]/div[1]/h2")
	public WebElement isHomePageVisible;
	@FindBy(xpath="//*[@id=\"contact-page\"]/div[2]/div[1]/div/h2")
	public WebElement isContactUsVisible;
	@FindBy(name="name")
	WebElement nameTxt;
	@FindBy(name="email")
	WebElement emailTxt;
	@FindBy(name="subject")
	WebElement subjectTxt;
	@FindBy(id="message")
	WebElement messageTxt;
    // Upload file

    @FindBy(name = "upload_file")
    WebElement uploadFile;

    // Submit button
    @FindBy(name = "submit")
    WebElement submitBtn;

    // Success message
    @FindBy(xpath = "//*[@id=\"contact-page\"]/div[2]/div[1]/div/div[2]")
    public WebElement successMsg;

    // Home button
    @FindBy(xpath = "//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[1]/a")
    WebElement homeBtn;


    public void userCanContact(String name,
                               String email,
                               String subject,
                               String message) {

        nameTxt.sendKeys(name);
        emailTxt.sendKeys(email);
        subjectTxt.sendKeys(subject);
        messageTxt.sendKeys(message);
    }

    public void uploadAttachment(String path) {
        uploadFile.sendKeys(path);
    }

    public void submitContactForm() {
      submitBtn.click();;

        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public void returnToHomePage() {
      homeBtn.click();;
    }
}
