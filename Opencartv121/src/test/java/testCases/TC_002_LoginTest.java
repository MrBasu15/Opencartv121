package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass{
	@Test(groups={"Sanity","Master"})
	public void verifyLogin() {
		try {
			logger.info("*** Startinng TC_002_LoginTest ***");
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
			lp.clickLogin();
			
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isMyAccountExist();
			
			Assert.assertEquals(targetPage, true,"Login Failed");
			
		} 
		catch (Exception e) {
			Assert.fail();
		}
		logger.info("*** Finished TC_002_LoginTest ***");
	}
}
