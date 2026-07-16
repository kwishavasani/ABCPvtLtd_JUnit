package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver; 

	
	@FindBy (id="email")
	WebElement Email; 
	
	@FindBy (id="password")
	WebElement Password;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginBtn;
	
	public LoginPage (WebDriver driver ) {
		this.driver = driver; 
		PageFactory.initElements(driver, this);
	}

	
	
	public void Login (String userEmail, String userPassword) {
		
		Email.sendKeys(userEmail);
		Password.sendKeys(userPassword);
		loginBtn.click();
		
	}

}
 