package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	//global declaration
	WebDriver driver;
	
	
	//constructor
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	
	//locators

	@FindBy(xpath="//a[@title='My Account']") WebElement dropdownbtn_myAcc_loc;
	@FindBy(xpath="//a[normalize-space()='Register']") WebElement dropdown_reg_btn_loc;
	@FindBy(xpath="//a[normalize-space()='Login']") WebElement dropdown_login_btn_loc;
	
	
	//action methods
	
	public void clickMyAccount() {
		dropdownbtn_myAcc_loc.click();
	}
	
	public void clickRegister() {
		dropdown_reg_btn_loc.click();
	}
	
	public void clickLogin() {
		dropdown_login_btn_loc.click();
	}
	
	
}
