package com.cucumstepdefinition;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksClass extends BaseClass {

	@Before
	public void beforeExecution() {
		launchbrowser();
		maximizeWindow();
		loadUrl("https://www.demoblaze.com/index.html");
		
		
		
		
		}
	
	@After
	public void afterExecution() {
	quitBrowser();
	}
	
	
}
