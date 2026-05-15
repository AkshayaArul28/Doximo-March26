package org.pojo;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOJOClass extends BaseClass {
	
	public LoginPOJOClass() {
		PageFactory.initElements(driver, this);   //PageFactory-->Class
	}							                //driver err:use extends keyword

	//pagewise locators
	
	@FindBy(id="login2")  //declare webelement as private
	private WebElement loginIn;  //no need of list<WebElement>.we are finding single webelement her
	
	 @FindBy(id="loginusername")
	 private WebElement txtUser;
	 
	 @FindBy(id="loginpassword")
	 private WebElement txtPass;
	 
	 @FindBy(xpath="//button[@onclick='logIn()']")
	 private WebElement btn;

	 
	 public WebElement getLoginIn() {
		 return loginIn;
	 }

	 public WebElement getTxtUser() {
		 return txtUser;
	 }

	 public WebElement getTxtPass() {
		 return txtPass;
	 }

	 public WebElement getBtn() {
		 return btn;
	 }
	 
	
	
}
