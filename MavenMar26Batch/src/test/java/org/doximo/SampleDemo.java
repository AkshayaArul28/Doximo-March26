package org.doximo;

import java.util.Date;


import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

public class SampleDemo {

	 public static WebDriver driver;				
					
	@BeforeClass     
	public static void launch() {
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.demoblaze.com/");
	}
	
	
	
	@Test    
	public void tc1() {
	
	driver.findElement(By.id("login2")).click();
	WebElement txtUser = driver.findElement(By.id("loginusername"));
	txtUser.sendKeys("yoga123");
	String name = txtUser.getAttribute("value");
	Assert.assertEquals("verify username", "yoga123", name);
	
	WebElement txtPass = driver.findElement(By.id("loginpassword"));
	txtPass.sendKeys("Yoga@123");
	String passWord = txtPass.getAttribute("value1");
	Assert.assertEquals("verify password", "Yoga@123", passWord);
	
	driver.findElement(By.xpath("//button[@onclick='logIn()']")).click();
	
	
	String title = driver.getTitle();
	boolean b = title.contains("HAI");
	Assert.assertTrue("verify title", b);
	
	
	}
	
	
	
}
