package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.wipro.automation.saucedemo.utilities.ReadProperties;

public class SignupPage 
{

	WebDriver driver;
	
	public SignupPage(WebDriver driver)
	{
		this.driver=driver;
	}

	public void click_createnewaccountbttn() throws Exception
	{
		driver.findElement(By.xpath(ReadProperties.readelement("login_createnewaccount_xpath"))).click();
	}
	
	
	public void enter_firstname(String fname) throws Exception
	{
		driver.findElement(By.name(ReadProperties.readelement("signup_firstname_name"))).sendKeys(fname);
	}
	
	public void select_dob_day(String day) throws Exception
	{
		Select dob_day = new Select(driver.findElement(By.name(ReadProperties.readelement("signup_dob_day_name"))));
		dob_day.selectByVisibleText(day);
	}
	
	public void click_radioMale() throws Exception
	{
		driver.findElement(By.xpath(ReadProperties.readelement("signup_gender_male_xpath"))).click();
	}
	
	public void click_submitbttn() throws Exception
	{
		driver.findElement(By.name(ReadProperties.readelement("signup_signup_name"))).click();
	}
	
}
