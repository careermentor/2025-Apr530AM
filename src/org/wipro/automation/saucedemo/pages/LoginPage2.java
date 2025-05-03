package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.wipro.automation.saucedemo.utilities.ReadProperties;

public class LoginPage2 
{

	WebDriver driver;
	
	public LoginPage2(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "email")
	WebElement username_textbox;
	
	@FindBy(name = "pass")
	WebElement password_textbox;
	
	@FindBy(css = "[type='submit']")
	WebElement loginbttn;
	
	public void enter_username(String uname) throws Exception
	{
		username_textbox.sendKeys(uname);
	}
	
	public void enter_password(String pass) throws Exception
	{
		password_textbox.sendKeys(pass);
	}
	
	
	public void click_loginbttn() throws Exception
	{
		loginbttn.click();
	}
	
}
