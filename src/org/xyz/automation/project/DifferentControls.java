package org.xyz.automation.project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class DifferentControls {

	WebDriver driver;

	@Test(enabled=false)
	public void universalorlandocheck()
	{
		driver  = new ChromeDriver();
		driver.get("https://www.universalorlando.com/web/en/us");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		
		driver.findElement(By.xpath("//span[text()='Explore Parks']")).click();
		driver.findElement(By.xpath("//span[text()='Islands of Adventure']")).click();
	
		System.out.println(driver.findElement(By.xpath("//h1[text()='Uncharted Imagination']")).getText());
		
		
	}
	
	@Test(enabled=true)
	public void launchbrowser() throws Exception {

		driver = new EdgeDriver();
		driver.manage().window().maximize();

		driver.navigate().to("https://www.thetestingworld.com/testings/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//WebElement username = driver.findElement(By.name("fld_username"));
		//username.sendKeys("john");
		
		driver.findElement(By.name("fld_username")).sendKeys("John");
		
		driver.findElement(By.id("datepicker")).sendKeys("09/20/2022");
		driver.findElement(By.xpath("//a[text()='20']")).click();
		
		boolean home_notselect = driver.findElement(By.cssSelector("[value='home']")).isSelected();
		System.out.println(home_notselect);
		
		driver.findElement(By.cssSelector("[value='home']")).click();
		
		boolean home_select = driver.findElement(By.cssSelector("[value='home']")).isSelected();
		System.out.println(home_select);
		
	//	driver.findElement(By.name("terms")).click();
		
		//driver.findElement(By.className("displayPopup")).click();
		
		//driver.findElement(By.xpath("//a[text()='X']")).click();
		
		//Select gen = new Select(driver.findElement(By.name("sex")));
		
		//gen.selectByIndex(1);  //Male
		//gen.selectByValue("2");  //Female
		//gen.selectByVisibleText("Male");
		//gen.selectByContainsVisibleText("Fem");
		
		//gen.deselectAll();
		
		//gen.selectByValue("1");
		//gen.deselectByValue("1");
		
		Select con = new Select(driver.findElement(By.name("country")));
		con.selectByVisibleText("United States");
		
		Select st = new Select(driver.findElement(By.name("state")));
		
		WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(30));
		
		//Thread.sleep(30000);
		
		wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.id("stateId")), "Hawaii"));
		
		
		
		st.selectByVisibleText("Florida");
		
		//boolean signup_enabled = driver.findElement(By.xpath("//input[@value='Sign up']")).isEnabled();
		//System.out.println(signup_enabled);
		
		//boolean signup_displayed = driver.findElement(By.xpath("//input[@value='Sign up']")).isDisplayed();
		//System.out.println(signup_displayed);
	}

}
