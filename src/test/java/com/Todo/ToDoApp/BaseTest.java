package com.Todo.ToDoApp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
	 public static WebDriver driver; 
	 
	    @BeforeSuite 
	    public void setup() { 
	 
	        driver = new ChromeDriver(); 
	 
	        driver.manage().window().maximize(); 
	 
	        
	 
	        driver.get("C:\\Users\\Anudip\\OneDrive\\Desktop\\TODOLISTSelenium\\TODO.html"); 
	 
	    } 
	 
	    @AfterSuite 
	    public void tearDown() { 
	 
	        if (driver != null) { 
	            driver.quit(); 
	        } 
	    }
}
