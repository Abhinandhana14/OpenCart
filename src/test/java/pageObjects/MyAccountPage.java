package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class MyAccountPage extends BasePage {

	//global declaration
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	//locators
	@FindBy(xpath = "//h2[normalize-space()='My Account']")
	WebElement text_loc;
	
	//@FindBy(xpath="(\"//a[@class='list-group-item'][normalize-space()='Logout']\")") WebElement logout_loc;
	
	@FindBy(xpath="(\"//a[@title='My Account']\")") WebElement myAcc_dropdown_loc;
	
	@FindBy(xpath="(//a[normalize-space()=\"Logout\"])[2]") WebElement logout_loc;
	
	@FindBy(xpath="\r\n"
			+ "(\"//a[@class='list-group-item'][normalize-space()='Login']\")\r\n"
			+ "(\"//body\")") WebElement login_loc;
	
	
	//action methods

	
	 public String getConfirmationMsg() {
		try {
			return text_loc.getText();
		} catch (Exception e) {
			return e.getMessage();
		}
	}
	 
	
	public boolean isMyAccountPageExist() {
		try {
			return text_loc.isDisplayed();
		}catch(Exception e) {
			return false;
		}
	}
	
	public void clickmyAccDropdown() {
		myAcc_dropdown_loc.click();
	}
	
	
	public void clickLogout() {
		logout_loc.click();
	}
		

	public void clickLogin() {
		login_loc.click();
	}
	
}
