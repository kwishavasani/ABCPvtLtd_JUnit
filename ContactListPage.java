package com.Pages;

import java.util.function.BooleanSupplier;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactListPage {

	WebDriver driver; 
	
	public ContactListPage (WebDriver driver) { 
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	// Click Add contact Button 
	 public void clickAddContact() {
	        driver.findElement(By.id("add-contact")).click();
	    }
	
	// Open Add a New Contact 
	 public void openContact(String Name) {
	        driver.findElement(By.xpath("//td[text()='" + Name + "']")).click();
	    }
	
	
	 // Verify Contact List page
    public boolean isContactListDisplayed() {
        return driver.getCurrentUrl().contains("contactList");
    }

	public BooleanSupplier isContactPresent(String string) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
