package org.testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNG1 {

	
	
	@Test(groups="smoke")
	private void tc1() { 
		Assert.assertTrue(false);           
		System.out.println("Test case 1");
		}
	
	@Test(dependsOnGroups="smoke",alwaysRun=true)  //if depends given,that test runs always last
	private void tc2() {                          //not want to skip, give alwaysRun=True
		System.out.println("Test case 2");
		}
	
	@Test(groups="smoke")
	private void tc3() {
		System.out.println("Test case 3");       //o/p:Test case 3 
		                                          //   test  case 2
	}
	
	
	
	
	
	
	
	
	//In general test cases print on ascending/alphabetical order
	//if no priority given then it is assigned zero
    //If priority given--> atmost -ve priority num first executes, then zero,then +ve
	
	//in TestNg,(enabled=false)not taken for execution..skipped
	//in junit we are using @Ignore
	
	//@Test(invocationCount=2)
	//to run a particular test case with given times
}
