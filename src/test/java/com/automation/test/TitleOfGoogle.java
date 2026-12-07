package com.automation.test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TitleOfGoogle {
	
	


	    @Test
	    public void verifyGoogleTitle() {

	        WebDriver driver = new ChromeDriver();

	        try {
	            driver.get("https://www.google.com");

	            String actualTitle = driver.getTitle();

	            System.out.println("Page Title: " + actualTitle);

	            Assert.assertTrue(
	                actualTitle.contains("Google"),
	                "Google title verification failed"
	            );

	        } finally {
	            driver.quit();
	        }
	    }
	}

