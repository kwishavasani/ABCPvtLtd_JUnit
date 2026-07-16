package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddContactPage {

	WebDriver driver;  
	
	
	@FindBy (id= "firstName")
    WebElement firstName; 
	
	@FindBy (id="lastName")
	WebElement lastName; 
	
	@FindBy (id="birthdate")
	WebElement birthdate; 
	
	@FindBy (id="email")
	WebElement email; 
	
	@FindBy (id="phone")
	WebElement phone; 
	
	@FindBy (id="street1")
	WebElement street1; 
	
	@FindBy (id="city")
	WebElement city; 
	
	@FindBy (id="stateProvince")
	WebElement stateProvince; 
	
	@FindBy (id="postalCode")
	WebElement postalCode; 	
	
	@FindBy (id="country")
	WebElement country; 
	
	@FindBy (id="submit")
	WebElement submitBtn;
	
	public void addContact(String fName,
            String lName,
            String dob,
            String emailAddress,
            String phoneNumber,
            String Address,
            String cityName,
            String state,
            String zipCode,
            String countryName) {

	firstName.sendKeys(fName);
	lastName.sendKeys(lName);
	birthdate.sendKeys(dob);
	email.sendKeys(emailAddress);
	phone.sendKeys(phoneNumber);
	street1.sendKeys(Address);
	city.sendKeys(cityName);
	stateProvince.sendKeys(state);
	postalCode.sendKeys(zipCode);
	country.sendKeys(countryName);
	submitBtn.click();
	
	}	
	
	
}


