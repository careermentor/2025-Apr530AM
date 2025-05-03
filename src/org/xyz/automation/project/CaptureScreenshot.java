package org.xyz.automation.project;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class CaptureScreenshot 
{

	public static void testResults(WebDriver driver, String name) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;  //will capture screenshot
		
		File f = ts.getScreenshotAs(OutputType.FILE);
		
		File fd = new File("./screenshots/" + name + ".png");
		
		//String loc = "Hyderabad";
		//System.out.println("I live in city called: " + loc + "this city is IT city");
		
		FileUtils.copyFile(f, fd);
		
	}
	
}
