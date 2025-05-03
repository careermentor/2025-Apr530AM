package org.wipro.automation.saucedemo.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitaiteBrowser;
import org.wipro.automation.saucedemo.pages.LoginPage;

public class LoginScenario extends InitaiteBrowser
{

	@Test
	public void tc01_login_funct_valid_credential() throws Exception
	{
		LoginPage login = new LoginPage(driver);
		
		login.enter_username("user1");
		login.enter_password("pass1");
		login.click_loginbttn();
		
		//because "this.driver" is null
		
	}
	
}
