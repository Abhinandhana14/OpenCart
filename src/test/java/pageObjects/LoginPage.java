package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	// global declaration
	WebDriver driver;

	// constructor
	public LoginPage(WebDriver driver) {
		super(driver);

	}

	// locators
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement email_input_loc;
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement pwd_input_loc;
	@FindBy(xpath = "//input[@value='Login']")
	WebElement btn_login_loc;
	

	// action methods

	public void enterEmail(String email) {
		email_input_loc.sendKeys(email);
	}

	public void enterPwd(String pwd) {
		pwd_input_loc.sendKeys(pwd);

	}

	public void clickLogin() {
		btn_login_loc.click();
	}

	public String getConfirmationMsg() {
		// TODO Auto-generated method stub
		return null;
	}

	
}
