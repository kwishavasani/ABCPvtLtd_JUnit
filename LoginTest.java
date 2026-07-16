package com.testDemo;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.Pages.ContactListPage;
import com.Pages.LoginPage;
import com.basetest.BaseTest;


public class LoginTest extends BaseTest {

    @Test
    
 
    
    public void verifyvalidLogin() {

    	
        LoginPage loginpage = new LoginPage(driver);
 
        loginpage.Login("kwishavasani99@gmail.com", "12345678");
     
        
     // Create Contact List Page object
        ContactListPage contactListPage = new ContactListPage(driver);

        // Verification
        assertTrue(contactListPage.isContactListDisplayed(),
                "Login Failed or Contact List Page not displayed");
    }
        
  


    }

   