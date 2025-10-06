package testCases;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import utilities.DataProviders;


public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="Datadriven")
	public void verify_loginDDT(String email, String pwd, String exp) {
		logger.info("*** started TC003_LoginDDT ***");
	try {
	
	HomePage hp=new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
	LoginPage lp=new LoginPage(driver);
	lp.setEmail(email);
	lp.setPassword(pwd);
	lp.clickLogin();
	MyAccountPage macc=new MyAccountPage(driver);
	boolean targetPage=macc.isMyAccountPageExists();
	

/*Data is valid - login success - test pass - logout
                  login failed - test failed
 
 Data is invalid - login success - test failed - logout
                   login failed - test pass
 */
	
	if(exp.equalsIgnoreCase("valid")) {
		if(targetPage==true) {
			macc.clickLogout();
			Assert.assertTrue(true);
		}
		else
		{
			Assert.assertTrue(false);
		}
	}
	if(exp.equalsIgnoreCase("invalid")) {
		if(targetPage==true) {
			macc.clickLogout();
			Assert.assertTrue(false);
		}
		else
		{
			Assert.assertTrue(true);
		}
	}
	}catch (Exception e) {
		Assert.fail();
	}
	logger.info("*** Finished TC003_LoginDDT ***");
	
	
	}
	

}
