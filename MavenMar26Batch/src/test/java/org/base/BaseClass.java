package org.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
public static WebDriver driver;  //webdriver common for all methods,so declare in class level
	 
	
	public static void launchbrowser() {          //if we give static in method
		WebDriverManager.chromedriver().setup();  //method name enough for calling	
		driver=new ChromeDriver();
		}
	
	public static void maximizeWindow(){
		driver.manage().window().maximize();
		}
		
	public static void loadUrl(String url) {
		driver.get(url);
		}
	
	public static void types(WebElement element,String name) {
	element.sendKeys(name);	
		}
	
	public static void btnlogin(WebElement e) {
	e.click();	
		}
	
	public static void homepage(WebElement d) {
	d.isDisplayed();	
	}
	
	public static void validate(WebElement model) {
	//Select s=new Select(model);
	model.isSelected();
	}
	
	public static void cart(WebElement p) {
	p.isSelected()	;

	}
	public static void quitBrowser() {
		driver.quit();
		}
}

