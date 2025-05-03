package org.xyz.automation.project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstAutomation {

	WebDriver driver;

	
	@BeforeMethod
	public void launchbrowser() throws Exception {

		driver = new EdgeDriver();
		driver.manage().window().maximize();

		driver.navigate().to("https://www.facebook.com/");
		/*
		Thread.sleep(5000);
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(5000);
		
		driver.navigate().back();
		Thread.sleep(5000);
		
		driver.navigate().forward();
		Thread.sleep(5000);
		
		driver.navigate().refresh();
		Thread.sleep(5000);
		*/
		

	}

	@AfterMethod
	public void closeBrowser() {
		//driver.close();
		//driver.quit();

	}

	@Test
	public void loginpage() {

		driver.findElement(By.id("email")).sendKeys("user1@gmail.com");
		driver.findElement(By.id("email")).clear();
		driver.findElement(By.id("email")).sendKeys("user2@gmail.com");
		
		//driver.findElement(By.name("pass")).sendKeys("pass12345");

		//driver.findElement(By.cssSelector("[type='submit']")).click();

	}

	@Test(enabled=false)
	public void signuppage() {

		driver.findElement(By.xpath("//a[text()='Create new account']")).click();

		driver.findElement(By.name("firstname")).sendKeys("John");

		driver.findElement(By.name("websubmit")).click();

	}

}
