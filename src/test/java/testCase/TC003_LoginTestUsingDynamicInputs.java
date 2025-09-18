package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginTestUsingDynamicInputs extends BaseClass {

	//test methods 
	@Test(dataProvider="logindata", dataProviderClass=DataProviders.class)
	public void DynamicLogins(String Username, String password, String Expected, String Actual) throws InterruptedException {
		
		logger.info(" *** Starting TC003_LoginTestUsingDynamicInputs *** ");
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
	
		logger.info(" *** We entered into login page *** ");
		
		LoginPage lp = new LoginPage(driver);
		lp.enterEmail(Username);
		lp.enterPwd(password);
		lp.clickLogin();
		
		
		MyAccountPage ap = new MyAccountPage(driver);
		boolean myAccount = ap.isMyAccountPageExist();
		
		/*
		String getConfirmationMsg = ap.getConfirmationMsg();
		
		if (getConfirmationMsg.equals("My Account")){
			Assert.assertTrue(true);
		}
		else {
			logger.error(" ****Test failed...*** ");
			logger.debug(" **debug logs...** ");
			Assert.assertTrue(false);
		}*/
		
		if (Expected.equalsIgnoreCase("Pass")) {
			if (myAccount==true) {
				//ap.clickmyAccDropdown();
				ap.clickLogout();
				Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
		}
		
		if (Expected.equalsIgnoreCase("Fail")) {
			if (myAccount==false) {
				//ap.clickmyAccDropdown();
				Thread.sleep(3000);
				ap.clickLogin();
				Assert.assertTrue(true);
			}
			else {
				ap.clickLogout();
				Assert.assertTrue(false);
			}
		}
		logger.info("****Test case 003 executed successfully*****");
		
	}
}
