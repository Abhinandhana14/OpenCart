package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObjects.HomePage;
import pageObjects.RegisterPage;

public class TC002_RegisterTest extends BaseClass {

	@Test
	public void registerTest() {
		
		try {
		logger.info(" *** Starting TC002_RegisterTest *** ");
		
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		
		logger.info("  *** Entered register page successfully ***  ");
		
		RegisterPage rg = new RegisterPage(driver);
		rg.enterFirstname("Abhi01");
		rg.enterLastname("nandhana01");
		rg.enterEmail("abhinandhana01@gmail.com");
		rg.enterTelephoneNum("9865478987");
		rg.enterPwd("abhinandhana01");
		rg.enterConfirmPwd("abhinandhana01");
		rg.clickContinue();
		
		} catch (Exception e) {
			logger.error(" ****Test failed...*** ");
			logger.debug(" **debug logs...** ");
			Assert.fail();
		}
		
		logger.info(" *** Completed TC002_LoginTest *** ");
	}
	
}
