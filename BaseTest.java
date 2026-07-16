package com.basetest;

import java.time.Duration;

import org.junit.gen5.api.AfterEach;
import org.junit.gen5.api.BeforeEach;
import org.junit.gen5.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	
	protected WebDriver driver; 
	
	@BeforeEach 
	
	public void setup() {
		
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
	
		driver.get("https://thinking-tester-contact-list.herokuapp.com");
		
	}
	
	   @AfterEach  
	   
	   public void tearDown() {
		   
		   driver.quit();
		   
	   }
	
}
