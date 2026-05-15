package org.doximo;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePojoClass extends BaseClass{
	
	public LoginPagePojoClass() {
		PageFactory.initElements(driver, this);   //PageFactory-->Class
	}							                //driver err:use extends keyword

	//pagewise locators
	
	@FindBy(id="login2")  //declare webelement as private
	private List<WebElement> loginIn;  //no need of list<WebElement>.we are finding single webelement her
	
	 @FindBy(id="loginusername")
	 private List<WebElement> txtUser;
	 
	 @FindBy(id="loginpassword")
	 private List<WebElement> txtPass;
	 
	 @FindBy(xpath="//button[@onclick='logIn()']")
	 private List<WebElement> btn;

	 
	 public List<WebElement> getLoginIn() {
		 return loginIn;
	 }

	 public List<WebElement> getTxtUser() {
		 return txtUser;
	 }

	 public List<WebElement> getTxtPass() {
		 return txtPass;
	 }

	 public List<WebElement> getBtn() {
		 return btn;
	 }
	 
	
	
	
	

}
