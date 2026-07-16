package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ContactDetailsPage {

	WebDriver driver;

	public ContactDetailsPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	// Edit Contact
	public void clickEditContact() {

		driver.findElement(By.id("edit-contact")).click();
	}

	// Delete Contact
	public void clickDeleteContact() {

		driver.findElement(By.id("delete")).click();
	}

	// Return to ContactList
	public void clickReturntoContactList() {

		driver.findElement(By.id("return")).click();
	}

//	 // Verify Contact Details page
//    public boolean isContactDetailsDisplayed() {
//        return driver.getCurrentUrl().contains("contactDetails");
//    }
    
}
