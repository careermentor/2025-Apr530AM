package org.wipro.automation.saucedemo.testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitaiteBrowser;
import org.wipro.automation.saucedemo.datagenerator.TestDataGenerator;
import org.wipro.automation.saucedemo.pages.LoginPage;

public class LoginScenario_DDF extends InitaiteBrowser
{

	@Test(dataProvider="ddf_data", dataProviderClass=TestDataGenerator.class)
	public void tc01_login_funct_valid_credential(String username, String password) throws Exception
	{
		LoginPage login = new LoginPage(driver);
		
		login.enter_username(username);
		login.enter_password(password);
		login.click_loginbttn();
	
	}
	
	
	
}
