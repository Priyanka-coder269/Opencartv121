package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountRegistrationPage;
import pageObject.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	
	
	@Test(groups= {"Regression","Master"})
	public void verify_account_registration() {
		
		logger.info("*** starting TC001_AccountRegistrationTest **** ");
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("clicked on MyAccount link");
		hp.clickRegister();
		logger.info("clicked on Registration link");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		logger.info("providing customer details");
		regpage.setFirstName(randomString());
		regpage.setLastName(randomString());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomNumeric());
		String password = randomAlphaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		logger.info("valiating expected message");
		String confmsg =regpage.getConfirmationMsg();
		if(confmsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test failed ");
			logger.debug("Debug_logs");
			Assert.assertTrue(false);
		}
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			Assert.fail();
			
		}
		logger.info("*** Finished TC001_AccountRegistrationTest **** ");
		
	}

	
}
