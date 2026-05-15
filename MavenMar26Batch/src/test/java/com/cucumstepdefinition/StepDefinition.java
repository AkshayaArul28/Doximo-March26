package com.cucumstepdefinition;

import org.base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.pojo.HomePgDB;
import org.pojo.LoginPOJOClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClass{
	
	HomePgDB l; //create obj to avoid staleelement exception
	
	public static WebDriver driver;
	
	@Given("User is on login page")
	public void user_is_on_login_page() {
		l=new HomePgDB();
		btnlogin(l.getLoginIn()); 
		  }
	
	@When("User enters the username,password and click the login button")
	public void user_enters_the_username_password_and_click_the_login_button() {
		l=new HomePgDB();
		types(l.getTxtUser(),"yoga123");
		types(l.getTxtPass(),"Yoga@123");
		btnlogin(l.getBtn());
		}
	
	@Then("User get success message")
	public void user_get_success_message() {
		System.out.println("DONE");
	   }
	

	@Given("User is on home page")
	public void user_is_on_home_page() {
		l=new HomePgDB();
		homepage(l.getHomepage());
	}
	
	@Given("user selects product")
	public void user_selects_product() {
		l=new HomePgDB();
		validate(l.getProduct());
	
	  }
	
	@Then("product should be clicked and opened")
	public void product_should_be_clicked_and_opened() {
		l=new HomePgDB();
		cart(l.getCart());
	 }
	
	@Then("User get done message")
	public void user_get_done_message() {
	    
	}

}
	



