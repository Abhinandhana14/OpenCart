package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC001_LoginTestUsingStaticInputs extends BaseClass {
	
	
	//webdriver declaration and
	//setup and teardown handled in baseclass
	
	
	//test methods
	@Test
	public void loginTest() {
		
		try {
		logger.info(" *** Starting TC001_LoginTest *** ");
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
	
		logger.info(" *** We entered into login page *** ");
		
		LoginPage lp = new LoginPage(driver);
		lp.enterEmail(p.getProperty("email"));
		lp.enterPwd(p.getProperty("pwd"));
		lp.clickLogin();
		
		logger.info(" ***Login Clicked successfully *** ");
		
		MyAccountPage ap = new MyAccountPage(driver);
		
		String getConfirmationMsg = ap.getConfirmationMsg();
		
		if (getConfirmationMsg.equals("My Account")){
			Assert.assertTrue(true);
		}
		else {
			logger.error(" ****Test failed...*** ");
			logger.debug(" **debug logs...** ");
			Assert.assertTrue(false);
		}
		
		} catch (Exception e) {
			
			Assert.fail();
		}
		logger.info(" *** Completed TC001_LoginTest *** ");
	}
	

}
