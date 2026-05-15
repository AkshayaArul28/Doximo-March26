package org.testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Asser { 
	
	public static WebDriver driver;
	
	@Parameters({"browser"})
	@Test
	private void tc1(String brw) {
		
		if(brw.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			}
		else if(brw.equals("edge")) {
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			}
		
	driver.get("https://www.linkedin.com/top-content?trk=guest_homepage-basic_guest_nav_menu_topContent");

	}
	 

}

//cross browser
/*   <?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="Suite" parallel="tests">
  <test name="chromeTest">
 <parameter name="browser" value="chrome"></parameter>
 <classes>
      <class name="org.testNG.Asser"/>
        
    </classes>
  </test> <!-- Test -->
   <test name="edgeTest">
 <parameter name="browser" value="edge"></parameter>
 <classes>
      <class name="org.testNG.Asser"/>
        
    </classes>
  </test> <!-- Test -->
  
</suite> <!-- Suite -->
 
 
*/