package org.wipro.automation.saucedemo.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitaiteBrowser;
import org.wipro.automation.saucedemo.pages.SignupPage;

public class SignupScenario extends InitaiteBrowser
{

	@Test
	public void tc02_signup_funct_valid_data() throws Exception
	{
		SignupPage sign = new SignupPage(driver);
		
		sign.click_createnewaccountbttn();
		sign.enter_firstname("John");
		sign.select_dob_day("5");
		
		sign.click_radioMale();
		sign.click_submitbttn();
		
	}
	
}
