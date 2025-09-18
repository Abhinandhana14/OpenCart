package pageObjects;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

	//global declaration
	WebDriver driver;
	
	//constructor
	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	//locators
	@FindBy(xpath="//input[@id='input-firstname']") WebElement input_firstname_loc;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement input_lastname_loc;
	@FindBy(xpath="//input[@id='input-email']") WebElement input_email_loc;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement input_telephone_loc;
	@FindBy(xpath="//input[@id='input-password']") WebElement input_pwd_loc;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement input_confirm_pwd_loc;
	@FindBy(xpath="//input[@name='agree']") WebElement checkbox_agree_loc;
	@FindBy(xpath="//input[@value='Continue']") WebElement click_continue_loc;
	
	
	
	//action methods
	public void enterFirstname(String firstname) {
		input_firstname_loc.sendKeys(firstname);
	}
	
	public void enterLastname(String lastname) {
		input_lastname_loc.sendKeys(lastname);
	}
	
	public void enterEmail(String email) {
		input_email_loc.sendKeys(email);
	}
	
	public void enterTelephoneNum(String TeleNum) {
		input_email_loc.sendKeys(TeleNum);
	}
	
	public void enterPwd(String pwd) {
		input_pwd_loc.sendKeys(pwd);
	}
	
	public void enterConfirmPwd(String Confirmpwd) {
		input_confirm_pwd_loc.sendKeys(Confirmpwd);
	}
	
	public void clickContinue() {
		click_continue_loc.click();
	}
	
	
	
}
