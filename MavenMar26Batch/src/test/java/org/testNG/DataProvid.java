package org.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProvid {
	
		public static WebDriver driver;
		
		@Test(dataProvider="sampleData")                         
		public void tc1(String mail,String pass) { 
			
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.demoblaze.com/");
			
			driver.findElement(By.id("login2")).click();
			
			WebElement txtUser = driver.findElement(By.id("loginusername"));
			txtUser.sendKeys(mail);
			
			WebElement txtPass = driver.findElement(By.id("loginpassword"));
			txtPass.sendKeys(pass);

            }
		
		@DataProvider(name="sampleData")
		public Object[][] data() {  //create (data) method
			                 // change to public and void to object 
  return new Object[][] {
	{"abc","abcdef"},
	{"ijk","ijklm"},
  };                 //semicolon
		}

	
	
	
}

