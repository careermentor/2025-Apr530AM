package org.xyz.automation.project;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class FetchData {

	WebDriver driver;

	@Test
	public void launchbrowser() throws Exception {

		//Step1
		
		driver = new EdgeDriver();
		driver.manage().window().maximize();

		String expURL = "https://www.facebook.com";
		
		driver.get(expURL);
		
		String actURL = driver.getCurrentUrl();
		System.out.println(actURL);
		
		//Assert.assertEquals(actURL, expURL,"This URL is not matched"); //Hard Assertion - failed
		
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(actURL, expURL);
		
		System.out.println("this step will not execute");
		//Step2
		
		//String ExpTitle = "Facebook – log in or sign up";
		
		//String actTitle = driver.getTitle();
		//System.out.println(actTitle);
		
		//Assert.assertEquals(actTitle, ExpTitle);
		
		sa.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
		
		//Step3
		
		String ExpUsernameTextbox = "Email address or phone number";
		
		String ActUsernameTextbox = driver.findElement(By.id("email")).getDomAttribute("placeholder");
		System.out.println(ActUsernameTextbox);
		sa.assertEquals(ActUsernameTextbox, ExpUsernameTextbox);
		
		//Step4
		
		String Exp_loginbttn = "Log in";
		
		String Act_loginbttn = driver.findElement(By.name("login")).getText();
		System.out.println(Act_loginbttn);
		
		sa.assertEquals(Act_loginbttn, Exp_loginbttn);
		
		Point login_loc = driver.findElement(By.name("login")).getLocation();
		System.out.println(login_loc);
		
		//System.out.println(driver.getPageSource());
		
		sa.assertAll();
	}
	
	@Test
	public void hanldekeyboard()
	{
		System.out.println("this is method handling keyboard");
	}

}
