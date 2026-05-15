package org.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleParameter {
	public static WebDriver driver;
	
	@Parameters({"email","pass"}) // if mismatch(email spelling)
	
	@Test                         //use @Optional in methods
	public void tc1(@Optional("xyz@gmail.com")String mail,String pass) { 
		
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

}
